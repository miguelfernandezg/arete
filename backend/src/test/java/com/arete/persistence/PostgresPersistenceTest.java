package com.arete.persistence;

import com.arete.AreteApplication;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.core.io.FileSystemResource;
import org.springframework.jdbc.datasource.init.ScriptUtils;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

@EnabledIfEnvironmentVariable(named = "ARETE_TEST_POSTGRES_PORT", matches = "[0-9]+")
class PostgresPersistenceTest {

    private static final String APP = "arete_app";
    private static final String MIGRATOR = "arete_migrator";
    private static final String APP_PASSWORD = "fake_app_password";
    private static final String MIGRATOR_PASSWORD = "fake_migrator_password";
    private static final String URL = "jdbc:postgresql://127.0.0.1:"
            + System.getenv("ARETE_TEST_POSTGRES_PORT") + "/arete_test?sslmode=disable";

    @Test
    void migratesFreshPostgresTwiceWithoutChangingAuthAndSeparatesRolePrivileges() throws SQLException {
        try (var admin = DriverManager.getConnection(URL, "postgres", "fake_admin_password");
             var sql = admin.createStatement()) {
            sql.execute("CREATE ROLE arete_provisioner LOGIN CREATEROLE PASSWORD 'fake_provisioner_password'");
            sql.execute("GRANT CREATE ON DATABASE arete_test TO arete_provisioner");
            try (var provisioner = DriverManager.getConnection(URL, "arete_provisioner", "fake_provisioner_password");
                 var bootstrap = provisioner.createStatement()) {
                provisioner.setAutoCommit(false);
                ScriptUtils.executeSqlScript(provisioner, new FileSystemResource("db/bootstrap.sql"));
                bootstrap.execute("ALTER ROLE arete_migrator PASSWORD 'fake_migrator_password'");
                bootstrap.execute("ALTER ROLE arete_app PASSWORD 'fake_app_password'");
                provisioner.commit();
                assertThat(scalar(provisioner, "SELECT pg_has_role(current_user, 'arete_migrator', 'SET')"))
                        .isEqualTo("f");
            }
            sql.execute("CREATE SCHEMA auth");
            sql.execute("CREATE TABLE auth.users (id integer PRIMARY KEY)");
            sql.execute("INSERT INTO auth.users VALUES (42)");

            startApplication();
            var history = migrationRecord(admin);
            assertThat(history).startsWith(MIGRATOR + ":");
            startApplication();
            assertThat(migrationRecord(admin)).isEqualTo(history);
            assertThat(scalar(admin, "SELECT id FROM auth.users")).isEqualTo("42");
            assertThat(scalar(admin, "SELECT count(*) FROM auth.users")).isEqualTo("1");

            try (var app = DriverManager.getConnection(URL, APP, APP_PASSWORD);
                 var migrator = DriverManager.getConnection(URL, MIGRATOR, MIGRATOR_PASSWORD)) {
                assertThat(scalar(app, "SELECT has_schema_privilege(current_user, 'arete', 'USAGE')"))
                        .isEqualTo("t");
                assertThat(scalar(migrator, "SELECT has_schema_privilege(current_user, 'arete', 'CREATE')"))
                        .isEqualTo("t");
                assertThat(scalar(app, "SELECT pg_has_role(current_user, 'arete_migrator', 'MEMBER')"))
                        .isEqualTo("f");
                assertPermissionDenied(app, "CREATE TABLE arete.app_should_not_create (id integer)");
                assertPermissionDenied(app, "SELECT * FROM arete.flyway_schema_history");
                assertPermissionDenied(app, "SELECT * FROM auth.users");
                assertPermissionDenied(migrator, "SELECT * FROM auth.users");
                assertPermissionDenied(migrator, "CREATE SCHEMA migrator_should_not_create");
            }
        }
    }

    private static void startApplication() throws SQLException {
        try (var context = new SpringApplicationBuilder(AreteApplication.class)
                .profiles("postgres")
                .web(WebApplicationType.NONE)
                .run("--spring.datasource.url=" + URL, "--spring.flyway.url=" + URL,
                        "--ARETE_DB_USER=" + APP, "--ARETE_DB_PASSWORD=" + APP_PASSWORD,
                        "--ARETE_MIGRATOR_USER=" + MIGRATOR, "--ARETE_MIGRATOR_PASSWORD=" + MIGRATOR_PASSWORD)) {
            assertThat(context.containsBean("entityManagerFactory")).isTrue();
            try (var runtime = context.getBean(DataSource.class).getConnection()) {
                assertThat(scalar(runtime, "SELECT current_user")).isEqualTo(APP);
            }
        }
    }

    private static String migrationRecord(Connection connection) throws SQLException {
        assertThat(scalar(connection, "SELECT count(*) FROM arete.flyway_schema_history WHERE version IS NOT NULL"))
                .isEqualTo("1");
        return scalar(connection, """
                SELECT installed_by || ':' || checksum || ':' || installed_on
                FROM arete.flyway_schema_history WHERE version = '1' AND success
                """);
    }

    private static String scalar(Connection connection, String query) throws SQLException {
        try (var sql = connection.createStatement(); var rows = sql.executeQuery(query)) {
            assertThat(rows.next()).isTrue();
            return rows.getString(1);
        }
    }

    private static void assertPermissionDenied(Connection connection, String statement) throws SQLException {
        try (var sql = connection.createStatement()) {
            assertThatExceptionOfType(SQLException.class).isThrownBy(() -> sql.execute(statement))
                    .satisfies(error -> assertThat(error.getSQLState()).isEqualTo("42501"));
        }
    }
}
