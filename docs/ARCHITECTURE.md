# Areté — Architecture

**Versión:** 1.0 (consolidada)  
**Documentos de referencia:** PRD.md, BUSINESS-RULES.md, DATA-MODEL.md y DESIGN.md

## 1. Objetivo arquitectónico

Arquitectura monolítica modular con frontend web independiente, backend Java y base de datos relacional administrada. Prioriza rapidez de desarrollo, separación de responsabilidades, seguridad y aislamiento de datos, mantenibilidad, reproducibilidad, comprobaciones automatizadas y ausencia de costes adicionales. No se incorporarán servicios o dependencias cuya complejidad no esté justificada por los requisitos.

## 2. Stack tecnológico

### Backend

- Java 25 LTS.
- Spring Boot 4.0.10 (versión acordada, a verificar durante la inicialización).
- Spring Web MVC, Spring Security y OAuth2 Resource Server.
- Spring Data JPA, Hibernate y Jakarta Bean Validation.
- Maven Wrapper.
- OpenAPI mediante Springdoc compatible con Spring Boot 4.

### Frontend

- React 19, TypeScript y Vite.
- Node.js 24 LTS y npm.
- React Router, CSS responsive y Recharts.
- Supabase JavaScript SDK.

### Persistencia e infraestructura

- Supabase PostgreSQL (versión proporcionada por el proyecto administrado).
- PostgreSQL JDBC Driver y HikariCP.
- Flyway, incluyendo su módulo de soporte para PostgreSQL.
- Supabase Auth y Brevo SMTP Free.

### Herramientas de pruebas disponibles

JUnit, Mockito, Spring Boot Test, MockMvc, Vitest y React Testing Library. La selección de las pruebas pertinentes y de herramientas adicionales justificadas corresponde a Gentle Shell según las necesidades del proyecto.

### Herramientas de desarrollo

Git, GitHub, GitHub Actions, Jira, Gentle Shell y OpenAI Codex.

Las versiones exactas de las restantes dependencias se establecerán durante la inicialización, verificando su compatibilidad y registrándolas en los archivos correspondientes (incluido package-lock.json). Cualquier cambio sustancial de las versiones o decisiones acordadas se propondrá para aprobación.

## 3. Arquitectura del backend

Organización package-by-feature con los módulos Profile (perfil y preferencias), Training (catálogo, rutinas y sesiones), Nutrition (registros nutricionales), Rest (sueño), Progress (peso y estadísticas) y Dashboard (agregación de indicadores).

Cada módulo utilizará las capas necesarias: Controller (endpoints REST), Service (lógica de negocio, autorización sobre recursos y transacciones), Repository (persistencia), Entity (modelo persistente) y DTO (contratos de entrada y salida). Los elementos transversales de seguridad, configuración y tratamiento de errores se organizarán en paquetes compartidos.

No se expondrán directamente entidades JPA mediante la API. Se utilizará inyección de dependencias mediante constructores. Los módulos podrán compartir servicios cuando exista una necesidad funcional, evitando dependencias circulares. No se implementarán microservicios, arquitectura distribuida ni mensajería en v1.0.

## 4. Arquitectura del frontend

Single Page Application responsive organizada por funcionalidades, separando páginas y navegación, componentes reutilizables, comunicación con la API, autenticación, hooks, tipos TypeScript, estilos y recursos visuales.

Áreas principales: Dashboard, Entrenamientos y rutinas, Nutrición, Descanso, Progreso, Perfil y configuración. Pantallas públicas: registro, inicio de sesión, confirmación de correo y recuperación de contraseña.

Se reutilizarán componentes de formularios, tablas, gráficos, estados vacíos y notificaciones. El estado utilizará inicialmente las capacidades nativas de React, sin librerías globales salvo necesidad justificada. Las rutas protegidas comprobarán la sesión sin sustituir la seguridad del backend. El idioma inicial será español.

La identidad visual aprobada se describe en DESIGN.md. Las imágenes en `docs/brand-references/` son referencias de marca, no recursos finales de producción; los recursos definitivos se crearán durante el desarrollo y se integrarán en el frontend. Se incorporarán modelos 3D interactivos reales y animaciones vinculadas al desplazamiento en puntos estratégicos, con alternativas estáticas o simplificadas. Se permiten dependencias justificadas de renderizado tridimensional y animación, elegidas según compatibilidad, rendimiento, licencias y coste cero. La preferencia de apariencia clara u oscura se conservará.

## 5. API REST

API propia bajo el prefijo `/api/v1`, con recursos principales:

- `/api/v1/profile`
- `/api/v1/exercises`
- `/api/v1/routines`
- `/api/v1/workouts`
- `/api/v1/nutrition`
- `/api/v1/sleep`
- `/api/v1/weight`
- `/api/v1/progress`
- `/api/v1/dashboard`

Los endpoints concretos se detallarán durante el desarrollo de cada funcionalidad. Comunicación JSON, métodos HTTP apropiados, códigos de estado coherentes y respuestas de error estructuradas mediante Problem Details. Fechas ISO 8601 y unidades de DATA-MODEL.md. API documentada con OpenAPI; documentación interactiva disponible en desarrollo, con exposición pública restringida según el despliegue.

## 6. Autenticación y autorización

Supabase Auth es el proveedor de identidad. El frontend utilizará su SDK oficial para registrar usuarios, confirmar direcciones de correo, iniciar y cerrar sesiones, renovar sesiones, solicitar recuperación de contraseña y establecer una nueva contraseña.

El frontend enviará los tokens de acceso a Spring Boot mediante la cabecera Authorization con esquema Bearer. Spring Security funcionará como OAuth2 Resource Server sin sesiones HTTP propias para la API.

Supabase Auth se configurará con claves de firma asimétricas compatibles con la validación mediante JWKS. El backend comprobará firma, emisor, audiencia esperada, vigencia y características necesarias para identificar a un usuario autenticado. El UUID se obtendrá del atributo `sub` del token validado.

La propiedad de los recursos se verificará en el backend. Nunca se confiará en identificadores de propietario proporcionados por el frontend. Todas las consultas y operaciones sobre datos privados estarán limitadas al usuario autenticado.

La autenticación utilizará las capacidades del SDK oficial sin mecanismos propios de renovación o almacenamiento de tokens. No se registrarán credenciales, tokens ni datos personales sensibles en logs. CORS permitirá exclusivamente orígenes autorizados de Areté. Las comprobaciones de aceptación deberán acreditar el rechazo de peticiones sin autenticación válida y de accesos cruzados entre usuarios.

## 7. Base de datos y persistencia

PostgreSQL administrado por Supabase. Esquema `auth` gestionado por Supabase Auth y esquema `arete` gestionado por Areté. Las entidades se ajustarán a DATA-MODEL.md.

Spring Boot accederá mediante JDBC, JPA e Hibernate. HikariCP gestionará un conjunto reducido de conexiones conforme a los límites gratuitos. Conexión directa cuando sea compatible; Session Pooler de Supabase si se necesita IPv4. Las conexiones remotas estarán protegidas mediante TLS y validación del servidor.

La Data API automática de Supabase permanecerá desactivada. Se utilizarán roles diferenciados para las operaciones habituales del backend y las migraciones. Las credenciales privilegiadas no se utilizarán para operaciones ordinarias. Se aplicarán restricciones de integridad en PostgreSQL y en la lógica de negocio cuando corresponda.

## 8. Migraciones de base de datos

Flyway gestionará el esquema `arete` mediante migraciones SQL versionadas en `backend/src/main/resources/db/migration/`. Cada modificación del esquema incluirá su migración. Las migraciones ya aplicadas no se modificarán; las correcciones utilizarán nuevas migraciones.

Hibernate utilizará `ddl-auto=validate` y no modificará automáticamente el esquema. Flyway no modificará las tablas internas administradas por Supabase Auth. Las migraciones utilizarán las credenciales autorizadas para esta finalidad.

## 9. Correo electrónico

Brevo SMTP Free se integrará directamente con Supabase Auth para la confirmación de correo y la recuperación de contraseña. Spring Boot no implementará un servicio propio de envío.

Los enlaces estarán limitados a las direcciones autorizadas de la aplicación. La caducidad de los tokens, los límites de frecuencia y el comportamiento de sesiones se configurarán mediante Supabase Auth. Se comprobará que el seguimiento de enlaces del proveedor de correo no interfiera con los enlaces de autenticación. Las credenciales SMTP se configurarán en Supabase, fuera del repositorio. Se verificará el remitente y el funcionamiento real dentro de las condiciones gratuitas.

## 10. Organización del repositorio

Monorepositorio GitHub para frontend, backend y documentación. Nombre técnico del proyecto y repositorio: `arete`. Paquete Java propuesto: `com.arete`. Clave Jira propuesta: `ARETE`, sujeta a disponibilidad. Estructura objetivo (a crear por Gentle Shell):

```text
backend/
frontend/
docs/
    PRD.md
    BUSINESS-RULES.md
    DATA-MODEL.md
    ARCHITECTURE.md
    DESIGN.md
    brand-references/
        logo-reference-light.png
        icon-reference-light.png
.github/workflows/
AGENTS.md
README.md
.gitignore
```

Los archivos de planificación y ejecución de Gentle Shell se generarán conforme a su funcionamiento nativo. No se crearán sistemas alternativos de planificación, delegación o memoria. El README será generado por Gentle Shell.

## 11. Configuración y secretos

Configuración dependiente del entorno mediante variables de entorno o mecanismos equivalentes. El frontend podrá disponer de URL pública de Supabase, clave publicable y URL de la API de Areté. El backend dispondrá de URL JDBC, credenciales PostgreSQL, credenciales diferenciadas para migraciones, emisor, audiencia, configuración de claves públicas y orígenes CORS.

Se proporcionarán archivos de ejemplo sin secretos. Los archivos con credenciales reales se excluirán de Git. Las claves privadas, credenciales administrativas y secretos de integración nunca estarán disponibles en el frontend. Los datos de pruebas y demostraciones públicas serán ficticios.

## 12. Entornos de ejecución

### Desarrollo

Frontend y backend locales. Podrán utilizar el proyecto Supabase configurado para desarrollo y demostración.

### Pruebas automatizadas

Datos ficticios y entornos aislados, sin credenciales reales ni envío de correos mediante Brevo. Las pruebas de integración utilizarán PostgreSQL compatible y reproducirán las dependencias mínimas del esquema de autenticación o un entorno local de Supabase cuando sea necesario. La autenticación y el correo reales se comprobarán en un entorno controlado.

### Demostración

La aplicación deberá ejecutarse siguiendo el README. Despliegue público deseable para el portfolio si existe una alternativa gratuita adecuada, pero no necesario para completar v1.0.

## 13. Integración continua y condiciones de entrega

GitHub Actions realizará comprobaciones automatizadas de backend y frontend sobre los pull requests, respetando las cuotas gratuitas. La CI cubrirá compilación backend mediante Maven Wrapper, pruebas automatizadas aplicables y migraciones; instalación frontend reproducible mediante npm ci, comprobación de tipos, análisis estático/linting, pruebas y compilación de producción. Las comprobaciones podrán reproducirse localmente. Las pruebas de integración podrán utilizar PostgreSQL aislado en CI.

Estas condiciones de entrega no prescriben el orden de ejecución, los agentes que deben intervenir ni una estrategia interna de pruebas. Gentle Shell decidirá las comprobaciones pertinentes a cada cambio mediante su funcionamiento nativo; no se exige un porcentaje arbitrario de cobertura.

La dirección del proyecto definirá y aprobará externamente el backlog, prioridades, dependencias y criterios de aceptación en Jira. Gentle Shell consultará las incidencias asignadas y mantendrá su estado y evidencias, sin modificar los requisitos ni crear trabajo nuevo sin autorización; GitHub conservará código, documentación y evidencias de entrega. El trabajo listo para ejecutar tendrá un objetivo y criterios verificables, dependencias identificadas y ninguna decisión bloqueante pendiente. Una tarea podrá cerrarse cuando satisfaga sus criterios, las comprobaciones aplicables sean correctas, no existan defectos bloqueantes ni vulnerabilidades críticas conocidas, la documentación afectada esté actualizada y los cambios estén vinculados al ticket, revisados, aprobados e integrados. La actualización de Jira reflejará el estado real. La integración en la rama principal requiere aprobación humana previa.

## 14. Restricciones arquitectónicas

- No integrar modelos de IA generativa en la aplicación.
- No contratar servicios adicionales de pago.
- No utilizar microservicios ni requerir Kubernetes.
- Docker no será obligatorio para la ejecución ordinaria local.
- No duplicar mecanismos de autenticación de Supabase.
- No acceder a datos de negocio mediante PostgREST ni sustituir la API REST propia por CRUD automático.
- No introducir capas o patrones sin necesidad concreta.
- No modificar la configuración global ni el flujo nativo de Gentle Shell para este proyecto.

## 15. Criterio de evolución

La arquitectura podrá ampliarse en versiones posteriores cuando los requisitos lo justifiquen. Toda modificación sustancial de la arquitectura aprobada requerirá justificación y aprobación previa. Se priorizará una aplicación funcional, segura, mantenible y terminada, junto con la validación del flujo de desarrollo asistido por agentes.
