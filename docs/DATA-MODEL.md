# Areté — Data Model

**Versión:** 1.0 (consolidada)  
**Base de datos:** Supabase PostgreSQL  
**Documentos de referencia:** PRD.md y BUSINESS-RULES.md

## 1. Gestión de identidad

Supabase Auth gestionará las cuentas, credenciales, sesiones y mecanismos de recuperación de contraseña mediante su esquema interno `auth`. La aplicación utilizará el UUID del usuario autenticado para asociar los datos funcionales a su propietario. No se crearán tablas propias de contraseñas, sesiones de autenticación ni tokens de recuperación. Flyway gestionará exclusivamente el esquema de datos de Areté, sin modificar las tablas internas administradas por Supabase.

## 2. Entidades principales

### Profile — profiles

Representa el perfil funcional del usuario.

| Atributo | Descripción |
|---|---|
| id | UUID, clave primaria y referencia a auth.users.id |
| name | Nombre del usuario |
| timezone | Zona horaria del usuario |
| created_at | Fecha de creación |
| updated_at | Última modificación |

El correo electrónico se gestionará desde Supabase Auth y no se duplicará en esta tabla. El perfil se inicializará de forma idempotente desde el backend cuando el usuario acceda por primera vez con una identidad válida.

### Exercise — exercises

Catálogo compartido de ejercicios de fuerza.

| Atributo | Descripción |
|---|---|
| id | Identificador único |
| name | Nombre del ejercicio |
| muscle_group | Grupo muscular principal |
| description | Descripción opcional |

El catálogo inicial se cargará mediante migraciones y será de solo lectura para los usuarios.

### Routine — routines

Plantilla reutilizable de entrenamiento.

| Atributo | Descripción |
|---|---|
| id | Identificador único |
| user_id | UUID del perfil propietario |
| name | Nombre de la rutina |
| description | Descripción opcional |
| created_at | Fecha de creación |
| updated_at | Última modificación |

### RoutineItem — routine_items

Actividad planificada dentro de una rutina.

| Atributo | Descripción |
|---|---|
| id | Identificador único |
| routine_id | Rutina correspondiente |
| activity_type | STRENGTH, RUNNING o WALKING |
| exercise_id | Ejercicio de fuerza, cuando corresponda |
| position | Orden de ejecución |
| target_sets | Series previstas |
| target_reps | Repeticiones previstas |
| target_weight_kg | Carga prevista opcional |
| target_duration_seconds | Duración prevista |
| target_distance_meters | Distancia prevista |

Los atributos obligatorios dependerán de la modalidad de actividad. Los campos no aplicables permanecerán nulos.

### WorkoutSession — workout_sessions

Representa un entrenamiento realizado.

| Atributo | Descripción |
|---|---|
| id | Identificador único |
| user_id | UUID del perfil propietario |
| routine_id | Rutina de origen opcional |
| name | Nombre conservado del entrenamiento |
| date | Fecha de realización |
| notes | Observaciones opcionales |
| created_at | Fecha de creación |

Una sesión podrá registrarse sin estar asociada a una rutina.

### SessionItem — session_items

Actividad efectivamente realizada durante una sesión.

| Atributo | Descripción |
|---|---|
| id | Identificador único |
| session_id | Sesión correspondiente |
| activity_type | STRENGTH, RUNNING o WALKING |
| exercise_id | Ejercicio de fuerza, cuando corresponda |
| name | Nombre conservado en el historial |
| position | Orden de ejecución |
| duration_seconds | Duración realizada |
| distance_meters | Distancia realizada |

Las actividades se almacenarán independientemente de los datos planificados. Las actividades cardiovasculares requerirán duración y distancia positivas. Las actividades de fuerza se asociarán a sus correspondientes series.

### StrengthSet — strength_sets

Serie realizada dentro de una actividad de fuerza.

| Atributo | Descripción |
|---|---|
| id | Identificador único |
| session_item_id | Actividad correspondiente |
| set_number | Número de serie |
| repetitions | Repeticiones realizadas |
| weight_kg | Carga utilizada |

### FoodEntry — food_entries

Registro individual del consumo de un alimento.

| Atributo | Descripción |
|---|---|
| id | Identificador único |
| user_id | UUID del perfil propietario |
| date | Fecha de consumo |
| meal_type | Tipo de comida |
| food_name | Nombre del alimento |
| quantity | Cantidad consumida |
| quantity_unit | GRAMS, MILLILITERS o UNITS |
| calories | Kilocalorías consumidas |
| protein_g | Proteínas en gramos |
| carbohydrates_g | Carbohidratos en gramos |
| fat_g | Grasas en gramos |

Los registros se agruparán por fecha y tipo de comida. Los totales nutricionales no se almacenarán de forma independiente.

### SleepRecord — sleep_records

Registro de descanso del usuario.

| Atributo | Descripción |
|---|---|
| id | Identificador único |
| user_id | UUID del perfil propietario |
| date | Fecha de despertar |
| duration_minutes | Duración del sueño |
| bedtime | Instante de acostarse, opcional |
| wake_time | Instante de despertar, opcional |
| quality | Calidad subjetiva de 1 a 5, opcional |

Cuando se proporcionen las horas de acostarse y despertarse, ambas deberán estar presentes y la duración se calculará a partir de ellas.

### WeightRecord — weight_records

Registro de peso corporal.

| Atributo | Descripción |
|---|---|
| id | Identificador único |
| user_id | UUID del perfil propietario |
| date | Fecha del registro |
| weight_kg | Peso corporal en kilogramos |

## 3. Relaciones

| Entidad principal | Entidad relacionada | Cardinalidad |
|---|---|---|
| auth.users | Profile | 1:0..1 |
| Profile | Routine | 1:N |
| Profile | WorkoutSession | 1:N |
| Profile | FoodEntry | 1:N |
| Profile | SleepRecord | 1:N |
| Profile | WeightRecord | 1:N |
| Routine | RoutineItem | 1:N |
| Routine | WorkoutSession | 1:N, referencia opcional |
| Exercise | RoutineItem | 1:N, referencia condicional |
| Exercise | SessionItem | 1:N, referencia condicional |
| WorkoutSession | SessionItem | 1:N |
| SessionItem | StrengthSet | 1:N para fuerza |

Las referencias a Exercise serán obligatorias exclusivamente en las actividades de fuerza.

## 4. Integridad y persistencia

- Profile utilizará el UUID proporcionado por Supabase Auth.
- Las restantes entidades utilizarán identificadores numéricos generados por PostgreSQL.
- Se utilizarán claves foráneas para garantizar la integridad referencial.
- Los registros de peso y descanso tendrán una restricción única por usuario y fecha.
- Las posiciones de las actividades serán únicas dentro de cada rutina o sesión.
- La numeración de series será única dentro de cada actividad.
- Las magnitudes decimales utilizarán tipos de precisión fija.
- Las fechas diarias utilizarán el tipo DATE.
- Los instantes temporales completos utilizarán TIMESTAMPTZ.
- Las duraciones se almacenarán en segundos o minutos enteros, según el atributo.
- Las distancias se almacenarán en metros.
- Los índices se definirán según las consultas principales, especialmente por usuario y fecha.
- Las sesiones, actividades y series se guardarán mediante operaciones transaccionales.
- Se aplicarán restricciones de integridad en PostgreSQL y validaciones adicionales en Spring Boot.
- Las migraciones se gestionarán mediante Flyway.
- Hibernate validará la correspondencia entre entidades y esquema.

## 5. Eliminación de registros

- Eliminar una rutina eliminará sus actividades planificadas, pero no sus entrenamientos históricos.
- Las sesiones vinculadas a una rutina eliminada conservarán sus datos y perderán únicamente la referencia a la rutina original.
- Eliminar una sesión eliminará sus actividades y series asociadas.
- Eliminar registros nutricionales, de descanso o peso actualizará las estadísticas correspondientes.
- La eliminación administrativa de una cuenta de Supabase eliminará su perfil y registros funcionales asociados mediante las relaciones definidas.
- El catálogo de ejercicios no podrá eliminarse desde la interfaz de usuario.

## 6. Datos calculados

No necesitarán tablas independientes los totales nutricionales diarios, ritmo medio de carrera y caminata, velocidad media, distancia acumulada, cargas máximas por ejercicio, evolución del peso corporal, medias de descanso, número de entrenamientos realizados ni indicadores del dashboard. Todos se calcularán a partir de los registros persistidos.

## 7. Seguridad y acceso a datos

- El frontend utilizará Supabase exclusivamente para las operaciones de autenticación.
- Las operaciones sobre datos funcionales se realizarán mediante la API REST de Spring Boot.
- La API de datos automática de Supabase permanecerá desactivada.
- Las tablas funcionales utilizarán un esquema propio denominado `arete`.
- Los permisos directos sobre dicho esquema estarán limitados a los roles autorizados del backend y de migraciones.
- Spring Boot utilizará credenciales de base de datos almacenadas fuera del código fuente.
- Se utilizarán permisos diferenciados para la ejecución ordinaria de la aplicación y las migraciones.
- El backend verificará la propiedad de los registros utilizando la identidad obtenida del JWT validado.
- Las credenciales privilegiadas no estarán disponibles en el frontend.
- Las comprobaciones de aceptación incluirán intentos de acceso cruzado entre usuarios.

## 8. Convenciones

- Nombres de tablas y columnas en inglés y snake_case.
- Entidades Java en PascalCase.
- Identificadores y atributos Java en camelCase.
- Enumeraciones para modalidades y categorías.
- Tipos BigDecimal para magnitudes decimales en Java.
- Unidades de medida consistentes en toda la aplicación.

La implementación física del esquema se realizará durante el desarrollo mediante las migraciones correspondientes.
