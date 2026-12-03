# Areté — Product Requirements Document (PRD)

**Versión del documento:** 1.0 (consolidada)  
**Versión objetivo del producto:** 1.0  
**Nombre:** Areté (Arete o arete en contextos técnicos)  
**Fecha:** 25/11/2026

## 1. Descripción del producto

Areté es una aplicación web responsive de seguimiento personal de la actividad física, alimentación, descanso y progreso. Su finalidad es proporcionar al usuario un espacio centralizado desde el que organizar sus rutinas, registrar sus actividades y hábitos diarios, consultar su historial y visualizar su evolución a lo largo del tiempo.

La aplicación será multiusuario y garantizará la independencia y privacidad de los registros personales.

## 2. Contexto y objetivos

### Objetivo funcional

Desarrollar una aplicación fitness completa, funcional, intuitiva y visualmente atractiva que pueda utilizarse desde ordenadores, tabletas y dispositivos móviles.

### Objetivo de ingeniería

Diseñar, ejecutar y evaluar un flujo de desarrollo de software asistido por agentes de inteligencia artificial mediante la integración de Gentle Shell, OpenAI Codex, Jira y GitHub. Se pretende evaluar su grado de automatización, productividad, calidad, trazabilidad y potencial de aplicación en entornos empresariales, manteniendo la supervisión humana.

El producto y las conclusiones del proceso podrán utilizarse como demostración profesional en el portfolio y en publicaciones de LinkedIn. La rapidez de entrega será prioritaria sin comprometer la seguridad, la funcionalidad ni la calidad esenciales.

## 3. Público objetivo

Personas adultas interesadas en registrar sus entrenamientos, alimentación, descanso y evolución física, independientemente de su nivel de experiencia deportiva. La aplicación está destinada al seguimiento personal y no pretende sustituir servicios médicos, nutricionales ni de entrenamiento profesional.

## 4. Requisitos funcionales

### RF-01. Usuarios y autenticación

- Registro de nuevos usuarios y confirmación del correo electrónico.
- Inicio y cierre de sesión.
- Recuperación de contraseña por correo electrónico mediante enlace temporal seguro y pantalla para establecer una nueva contraseña.
- Gestión básica del perfil personal.
- Acceso exclusivo a los datos propios de cada usuario.
- Persistencia de la información entre sesiones.

### RF-02. Entrenamientos

- Biblioteca básica de ejercicios de fuerza.
- Creación, consulta, edición y eliminación de rutinas.
- Posibilidad de combinar ejercicios de fuerza, carrera continua y caminatas dentro de una rutina.
- Registro de sesiones planificadas o independientes.
- Registro de series, repeticiones y cargas en ejercicios de fuerza.
- Registro de duración y distancia en actividades de carrera y caminata.
- Cálculo automático del ritmo medio en actividades cardiovasculares.
- Consulta, edición y eliminación de sesiones realizadas.
- Historial de entrenamientos.

### RF-03. Nutrición

- Registro manual de alimentos y comidas.
- Clasificación por tipo de comida y fecha.
- Registro de cantidades, calorías, proteínas, carbohidratos y grasas.
- Cálculo automático de los totales nutricionales diarios.
- Consulta, edición y eliminación de registros.
- Historial de alimentación.

### RF-04. Descanso

- Registro manual de las horas y minutos de sueño.
- Posibilidad de registrar la hora de acostarse y despertarse.
- Registro opcional de la calidad subjetiva del sueño.
- Consulta, edición y eliminación de registros.
- Cálculo de la duración media del sueño.
- Visualización del historial de descanso.

### RF-05. Progreso

- Registro del peso corporal.
- Visualización de su evolución mediante gráficos.
- Seguimiento de la progresión de cargas por ejercicio.
- Estadísticas de distancia, duración y ritmo en actividades cardiovasculares.
- Estadísticas de entrenamientos realizados.
- Evolución de los registros nutricionales y de descanso.
- Filtrado de estadísticas por intervalos temporales.

### RF-06. Dashboard

- Resumen general de la actividad del usuario.
- Visualización de los últimos entrenamientos realizados.
- Resumen nutricional diario.
- Último registro de descanso.
- Último peso corporal registrado.
- Indicadores básicos de evolución.
- Accesos rápidos a las principales funcionalidades.

## 5. Requisitos no funcionales

- Interfaz moderna, intuitiva, consistente y responsive para ordenador, tableta y móvil, conforme a DESIGN.md.
- Identidad visual neoclásica premium, modos claro y oscuro con preferencia persistente, al menos una composición escultórica 3D interactiva real y una experiencia vinculada al desplazamiento; podrán coincidir en una composición. Alternativa visual para dispositivos incompatibles y respeto de la reducción de movimiento.
- Formularios con validaciones comprensibles, estados de carga, error y ausencia de datos; confirmación de operaciones destructivas.
- Accesibilidad básica: elementos semánticos, etiquetas, navegación por teclado, contraste suficiente y comunicación de estados sin depender exclusivamente del color.
- Persistencia mediante una base de datos relacional.
- Validación de datos en frontend y backend.
- Autenticación segura y aislamiento de datos entre usuarios.
- Código mantenible y API REST documentada.
- Pruebas automatizadas de los comportamientos principales; evidencias de los criterios de aceptación y de seguridad.
- Ausencia de credenciales o secretos en el repositorio; datos ficticios en pruebas y demostraciones públicas.
- Tecnologías y servicios sin gastos adicionales para desarrollo y ejecución local.

## 6. Exclusiones de la versión 1.0

- Integración de inteligencia artificial generativa.
- Recomendaciones personalizadas de entrenamiento o nutrición.
- Integración con relojes inteligentes y dispositivos externos.
- Seguimiento GPS y mapas de actividades.
- Reconocimiento de alimentos mediante fotografías.
- Escaneo de códigos de barras.
- Redes sociales y funciones comunitarias.
- Suscripciones y sistemas de pago.
- Aplicaciones móviles nativas.
- Notificaciones inteligentes.

Estas funcionalidades podrán evaluarse en versiones posteriores.

## 7. Criterios de éxito y finalización de la versión 1.0

La versión 1.0 estará funcionalmente completada cuando un usuario pueda registrarse, confirmar su correo, iniciar y cerrar sesión, recuperar su contraseña, gestionar rutinas, registrar entrenamientos, alimentación, descanso y peso corporal, y consultar su historial y evolución desde una interfaz responsive.

- La identidad y experiencia visual, incluidos los requisitos 3D y de desplazamiento, cumplirán DESIGN.md; las funciones seguirán disponibles sin renderizado 3D. Los recursos definitivos de marca, incluidos logotipo, isotipo y favicon, se crearán a partir de las referencias aprobadas y cumplirán las condiciones de calidad y variantes descritas en DESIGN.md.
- Todas las funcionalidades incluidas en el PRD y sus criterios de aceptación estarán satisfechos; se comprobarán los recorridos principales de extremo a extremo.
- La información persistirá entre sesiones. Ningún usuario podrá consultar, modificar o eliminar registros privados de otro usuario, ni siquiera conociendo sus identificadores.
- Las reglas de negocio y los casos de aceptación críticos se detallan en BUSINESS-RULES.md y se concretarán en los tickets correspondientes de Jira, definidos y aprobados externamente por la dirección del proyecto. Gentle Shell ejecutará los tickets asignados y podrá proponer mejoras sin alterar unilateralmente el alcance ni la aceptación.
- El proyecto podrá ejecutarse siguiendo el README; las comprobaciones automatizadas estarán operativas y no existirán defectos bloqueantes conocidos ni vulnerabilidades críticas conocidas.
- Se dispondrá de una demostración funcional y de conclusiones documentadas del experimento de ingeniería.
- El alojamiento público es deseable para el portfolio, pero no obligatorio si exige gastos adicionales.

## 8. Objetivo de evaluación del proceso

Se evaluará la automatización a partir de tickets, la planificación y delegación de Gentle Shell, la calidad del resultado, las pruebas, la trazabilidad entre Jira y GitHub, la intervención humana, el consumo de cuota y la reproducibilidad en diferentes funcionalidades. La evaluación será responsabilidad del responsable del proyecto y se apoyará en los registros existentes, sin exigir un sistema de monitorización adicional a los agentes. No se afirmarán ahorros de productividad sin una referencia comparativa suficiente.
