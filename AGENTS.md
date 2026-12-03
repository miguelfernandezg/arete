# Areté — Contexto del proyecto

Aplicación web responsive y multiusuario de seguimiento de entrenamiento físico, nutrición, descanso y progreso. Además de construir un producto funcional, el proyecto evalúa un flujo de ingeniería asistido por Gentle Shell, OpenAI Codex, Jira y GitHub. Prioridades: rapidez, seguridad, calidad y reproducibilidad.

## Referencias

- [docs/PRD.md](docs/PRD.md): visión, alcance, requisitos y criterios de éxito.
- [docs/BUSINESS-RULES.md](docs/BUSINESS-RULES.md): reglas de negocio.
- [docs/DATA-MODEL.md](docs/DATA-MODEL.md): entidades, relaciones e integridad.
- [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md): tecnologías, arquitectura y condiciones de entrega.

- [docs/DESIGN.md](docs/DESIGN.md): identidad visual y requisitos de experiencia.

Jira es la referencia para el trabajo, prioridades, dependencias, criterios de aceptación específicos y estado de las tareas. La dirección del proyecto (responsable humano, con asistencia externa) define y aprueba las épicas, historias, tareas, prioridades y criterios de aceptación, y asigna las incidencias. Gentle Shell ejecutará únicamente las incidencias asignadas; podrá proponer cambios o nuevas incidencias, pero no creará ni modificará el backlog, sus prioridades o criterios de aceptación sin autorización expresa. La planificación técnica interna corresponde a sus mecanismos nativos; podrá actualizar estados y evidencias del trabajo asignado conforme a la entrega real. GitHub es la referencia para el código, documentación versionada y revisiones. Comunicar las contradicciones entre estas fuentes antes de alterar decisiones aprobadas.

## Límites del proyecto

- Respetar la identidad visual aprobada en DESIGN.md. Las imágenes de `docs/brand-references/` son exclusivamente referencias: crear los recursos de marca definitivos de alta calidad según DESIGN.md, sin reutilizar directamente esos PNG como assets de producción. El diseño de la interfaz tiene libertad creativa dentro de DESIGN.md.
- No ampliar el alcance ni cambiar sustancialmente los requisitos o la arquitectura sin autorización.
- No incorporar IA generativa al producto v1.0 ni activar servicios de pago.
- No exponer credenciales, tokens ni datos personales; no publicar información privada ni realizar operaciones destructivas de especial impacto sin autorización.
- Los datos funcionales se gestionan exclusivamente mediante la API REST de Spring Boot.
- Mantener trazabilidad entre Jira y GitHub. La integración en la rama principal requiere aprobación humana previa.
- Comunicar los bloqueos de permisos o integraciones y los resultados reales; no dar por realizadas operaciones que no se hayan completado.

Este archivo aporta únicamente contexto específico del repositorio. Se utilizarán los mecanismos nativos de Gentle Shell y Gentle AI, sin reemplazar ni duplicar sus instrucciones, planificación, delegación, revisión o memoria.
