# Areté

Areté es una aplicación web de seguimiento de entrenamiento, nutrición, descanso y progreso. El arranque básico no requiere credenciales ni servicios externos. La persistencia se habilita con el perfil `postgres`; la autenticación aún no está integrada.

## Requisitos

- JDK 25. Configure `JAVA_HOME` si `java -version` selecciona otro JDK. Maven 3.9.16 se descarga mediante Maven Wrapper; en Linux y macOS se necesita `unzip` para verificar el ZIP fijado en un arranque con caché vacía.
- Node.js 24 y npm 11. Versiones comprobadas: Node.js 24.19.0 y npm 11.17.0.

## Ejecutar en local

Abra dos terminales desde la raíz del repositorio.

**Backend**

```sh
cd backend
./mvnw spring-boot:run
```

En Windows PowerShell, sustituya `./mvnw` por `.\mvnw.cmd`. Compruebe `http://localhost:8080/api/v1/status`: devuelve HTTP 200 y `{"status":"UP"}`. Los errores de la API usan Problem Details (`application/problem+json`).

Para consultar OpenAPI en desarrollo, arranque con `./mvnw spring-boot:run -Dspring-boot.run.profiles=dev`. El documento JSON está en `http://localhost:8080/v3/api-docs` y Swagger UI en `http://localhost:8080/swagger-ui.html`. Ambos están desactivados por defecto; no use el perfil `dev` en un despliegue público.

Para utilizar PostgreSQL (Supabase o una instancia aislada), siga la [guía de persistencia](docs/PERSISTENCE.md).

**Frontend**

```sh
cd frontend
npm ci
npm run dev
```

Abra la URL que imprime Vite (habitualmente `http://localhost:5173`). La pantalla inicial no necesita un backend en ejecución ni variables de entorno.

## Verificar

| Desde | Comandos | Resultado esperado |
| --- | --- | --- |
| `backend/` | `./mvnw -B -ntp package` | Pruebas HTTP y JAR ejecutable en `target/`. |
| `frontend/` | `npm ci`; `npm run typecheck`; `npm run lint`; `npm test`; `npm run build` | Instalación desde el lockfile, tipos, lint, pruebas y compilación en `dist/`. |

El [flujo de GitHub Actions](.github/workflows/checks.yml) ejecuta las comprobaciones en cada pull request. El trabajo `backend` usa un PostgreSQL 17 desechable y credenciales ficticias; el flujo no utiliza correo real ni secretos de producción.

Para reproducir también la prueba de migraciones y permisos, siga el [procedimiento con PostgreSQL 17 aislado](docs/PERSISTENCE.md#comprobar-antes-de-habilitar-un-entorno). Sin `ARETE_TEST_POSTGRES_PORT`, Maven omite esa prueba de integración, pero ejecuta las pruebas HTTP y de configuración.

## Trazabilidad de las entregas

1. Identifique la incidencia de Jira en el nombre de la rama (por ejemplo, `docs/arete-13-ci-traceability`) y en los mensajes de commit (por ejemplo, `docs: document CI and delivery traceability (ARETE-13)`).
2. Incluya la clave en el título del pull request (por ejemplo, `ARETE-13: Document CI and delivery traceability`) y enlace la incidencia en la descripción. Registre en Jira el enlace al PR y el estado real de la entrega.
3. Antes de integrar en `main`, compruebe los resultados de `backend` y `frontend` en el PR y obtenga la aprobación humana. Un resultado verde no sustituye esa aprobación.

## Estructura

- `backend/`: API Spring Boot, organizada por funcionalidad.
- `frontend/`: aplicación React con TypeScript y Vite.
- `docs/`: [arquitectura](docs/ARCHITECTURE.md), [producto](docs/PRD.md), [reglas de negocio](docs/BUSINESS-RULES.md), [modelo de datos](docs/DATA-MODEL.md) y [diseño](docs/DESIGN.md). Las imágenes de `docs/brand-references/` son solo referencias.

Los valores de ejemplo del backend están en `backend/src/main/resources/application.yml` y `application-dev.yml`. No incluya credenciales en esos archivos ni en Git.
