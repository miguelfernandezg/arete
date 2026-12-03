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

GitHub Actions ejecuta estas comprobaciones en los pull requests y habilita la prueba de migraciones y permisos contra PostgreSQL aislado. Sin `ARETE_TEST_POSTGRES_PORT`, Maven omite esa prueba de integración, pero ejecuta las pruebas HTTP y de configuración.

## Estructura

- `backend/`: API Spring Boot, organizada por funcionalidad.
- `frontend/`: aplicación React con TypeScript y Vite.
- `docs/`: [arquitectura](docs/ARCHITECTURE.md), [producto](docs/PRD.md), [reglas de negocio](docs/BUSINESS-RULES.md), [modelo de datos](docs/DATA-MODEL.md) y [diseño](docs/DESIGN.md). Las imágenes de `docs/brand-references/` son solo referencias.

Los valores de ejemplo del backend están en `backend/src/main/resources/application.yml` y `application-dev.yml`. No incluya credenciales en esos archivos ni en Git.
