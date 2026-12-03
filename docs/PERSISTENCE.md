# Preparar y verificar PostgreSQL

El perfil `postgres` aplica las migraciones a `arete` con un rol dedicado y arranca Hibernate en modo de validación. El arranque básico del [README](../README.md) sigue funcionando sin base de datos.

## Preparar el proyecto Supabase de desarrollo

1. En **Connect**, copie el host de **Direct connection**. Si la red solo dispone de IPv4, utilice el host de **Session pooler** (puerto `5432`), no el de Transaction pooler. Descargue el certificado raíz indicado para la conexión y guárdelo fuera del repositorio.
2. En **Integrations → Data API**, desactive **Enable Data API**. No añada `arete` a los esquemas expuestos. Esta configuración es del proyecto Supabase; Flyway no la cambia.
3. En una base nueva o preparada para Areté, ejecute una sola vez [`backend/db/bootstrap.sql`](../backend/db/bootstrap.sql) con un administrador que tenga `CREATEROLE` y permiso `CREATE` en la base. No necesita ser superusuario. Abra `psql` conectado al proyecto correcto con TLS verificado y, desde `backend/`, ejecute `\i db/bootstrap.sql` dentro de una transacción con `ON_ERROR_STOP`. Fije contraseñas distintas con `\password arete_migrator` y `\password arete_app` y guárdelas en el gestor de secretos. No use el administrador como credencial del backend.

Consulte las instrucciones oficiales de [conexión TLS de Supabase](https://supabase.com/docs/guides/database/connecting-to-postgres), [Data API](https://supabase.com/docs/guides/api/hardening-data-api#disable-the-data-api) y [pgJDBC](https://jdbc.postgresql.org/documentation/ssl/). No se requiere contratar un complemento de IPv4.

## Arrancar el backend con persistencia

Inyecte las variables en el proceso desde el entorno o el gestor de secretos. No ponga contraseñas en el comando, en un archivo versionado ni en el frontend.

| Variable | Valor |
| --- | --- |
| `ARETE_DB_HOST` | Host DNS exacto que indica **Connect**, sin protocolo ni parámetros. |
| `ARETE_DB_PORT`, `ARETE_DB_NAME` | `5432` y `postgres` por defecto. |
| `ARETE_DB_CA_CERT` | Ruta absoluta al certificado PEM fuera de Git. Codifique caracteres reservados de URL, por ejemplo, un espacio como `%20`. |
| `ARETE_DB_USER`, `ARETE_DB_PASSWORD` | `arete_app` y su contraseña gestionada. |
| `ARETE_MIGRATOR_USER`, `ARETE_MIGRATOR_PASSWORD` | `arete_migrator` y su contraseña gestionada. |

Con Session pooler, use `arete_app.<project-ref>` y `arete_migrator.<project-ref>` para el inicio de sesión; el rol de PostgreSQL no lleva el sufijo. Ambas conexiones JDBC usan `sslmode=verify-full`: el cliente rechaza un certificado no confiable o un nombre que no coincide. No sustituya el host por una IP ni rebaje el modo TLS.

Desde `backend/`:

```sh
./mvnw spring-boot:run -Dspring-boot.run.profiles=postgres
```

Flyway ejecuta `db/migration/V*.sql` y guarda el historial en `arete.flyway_schema_history`. El administrador conserva la propiedad de `arete`. El migrador puede crear objetos y conceder `USAGE` en ese esquema, sin asumir la identidad del administrador. El rol de aplicación tiene `USAGE` en `arete`, pero no puede crear objetos ni leer o editar el historial. Conceda en futuras migraciones solo los permisos necesarios para cada objeto nuevo. No modifique `auth` ni reescriba una migración aplicada: haga una nueva. Actualmente no hay entidades JPA de negocio; `ddl-auto=validate` no crea tablas y comprobará los mapeos a medida que se añadan.

## Comprobar antes de habilitar un entorno

- **CI y local aislado:** la prueba arranca el backend dos veces sobre un PostgreSQL 17 nuevo y comprueba el historial, los permisos de ambos roles y que el dato ficticio de `auth.users` no cambia. Para reproducirla localmente, prepare una instancia desechable y exclusiva en `127.0.0.1`, base `arete_test`, usuario `postgres` y contraseña ficticia `fake_admin_password`. La prueba crea los roles y esquemas: no ejecute contra una instancia compartida ni prepare los roles antes. Defina `ARETE_TEST_POSTGRES_PORT` con su puerto y ejecute `./mvnw -B -ntp package` desde `backend/`. Solo esa prueba de loopback desactiva TLS.
- **Supabase:** confirme el interruptor de Data API, arranque con el perfil `postgres` a través del endpoint elegido y verifique que Flyway registra `arete_migrator` como ejecutor. Con el rol de aplicación, `SELECT current_user` debe devolver `arete_app`; `SELECT 1 FROM arete.flyway_schema_history LIMIT 0` debe fallar por permisos. Compruebe con ambos roles que `SELECT 1 FROM auth.users LIMIT 0` se rechaza; la sesión no necesita leer datos reales. La prueba aislada no acredita estas comprobaciones del proveedor.
