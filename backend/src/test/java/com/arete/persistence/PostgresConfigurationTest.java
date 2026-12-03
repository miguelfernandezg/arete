package com.arete.persistence;

import org.junit.jupiter.api.Test;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.annotation.Configuration;

import static org.assertj.core.api.Assertions.assertThat;

class PostgresConfigurationTest {

    @Test
    void postgresProfileUsesVerifiedTlsForBothRolesAndRestrictsSchemaManagement() {
        try (var context = new SpringApplicationBuilder(ConfigurationProbe.class)
                .web(WebApplicationType.NONE)
                .profiles("postgres")
                .run("--ARETE_DB_HOST=database.example.test", "--ARETE_DB_CA_CERT=/private/test.crt",
                        "--ARETE_DB_USER=fake_app", "--ARETE_DB_PASSWORD=fake_app_password",
                        "--ARETE_MIGRATOR_USER=fake_migrator", "--ARETE_MIGRATOR_PASSWORD=fake_migrator_password")) {
            var config = context.getEnvironment();
            String expectedUrl = "jdbc:postgresql://database.example.test:5432/postgres"
                    + "?sslmode=verify-full&sslrootcert=/private/test.crt&currentSchema=arete";
            assertThat(config.getProperty("spring.datasource.url")).isEqualTo(expectedUrl);
            assertThat(config.getProperty("spring.flyway.url")).isEqualTo(expectedUrl);
            assertThat(config.getProperty("spring.datasource.username")).isEqualTo("fake_app");
            assertThat(config.getProperty("spring.datasource.password")).isEqualTo("fake_app_password");
            assertThat(config.getProperty("spring.flyway.user")).isEqualTo("fake_migrator");
            assertThat(config.getProperty("spring.flyway.password")).isEqualTo("fake_migrator_password");
            assertThat(config.getProperty("spring.datasource.hikari.maximum-pool-size")).isEqualTo("3");
            assertThat(config.getProperty("spring.datasource.hikari.minimum-idle")).isEqualTo("0");
            assertThat(config.getProperty("spring.flyway.schemas")).isEqualTo("arete");
            assertThat(config.getProperty("spring.flyway.default-schema")).isEqualTo("arete");
            assertThat(config.getProperty("spring.flyway.create-schemas")).isEqualTo("false");
            assertThat(config.getProperty("spring.flyway.clean-disabled")).isEqualTo("true");
            assertThat(config.getProperty("spring.jpa.properties.hibernate.default_schema")).isEqualTo("arete");
            assertThat(config.getProperty("spring.jpa.hibernate.ddl-auto")).isEqualTo("validate");
        }
    }

    @Configuration(proxyBeanMethods = false)
    static class ConfigurationProbe {
    }
}
