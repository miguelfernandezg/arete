# Areté — Business Rules

**Versión:** 1.0 (consolidada)  
**Documento de referencia:** PRD.md

## 1. Reglas generales

- RN-GEN-01. Cada usuario tendrá acceso exclusivamente a sus propios registros.
- RN-GEN-02. Las operaciones de creación, modificación y eliminación deberán validarse en el backend.
- RN-GEN-03. Las operaciones destructivas sobre datos personales requerirán confirmación en la interfaz.
- RN-GEN-04. Los registros históricos no podrán tener fechas futuras.
- RN-GEN-05. Se utilizará el sistema métrico: kilogramos, kilómetros, gramos, horas y minutos.
- RN-GEN-06. Las estadísticas se calcularán a partir de los registros persistidos.
- RN-GEN-07. Las semanas comenzarán el lunes y los períodos de consulta tendrán fechas inicial y final inclusivas.
- RN-GEN-08. Las fechas diarias se interpretarán según la zona horaria del usuario.

## 2. Usuarios y autenticación

- RN-USR-01. Cada usuario dispondrá de un identificador UUID proporcionado por Supabase Auth.
- RN-USR-02. El correo electrónico será obligatorio, único y utilizado para iniciar sesión.
- RN-USR-03. Supabase Auth gestionará las credenciales, contraseñas y sesiones.
- RN-USR-04. La aplicación no almacenará contraseñas ni tokens de autenticación en sus tablas de negocio.
- RN-USR-05. El registro requerirá la confirmación del correo electrónico.
- RN-USR-06. Cada usuario dispondrá de un perfil asociado a su identidad de Supabase Auth.
- RN-USR-07. El usuario podrá modificar su nombre y preferencias básicas.
- RN-USR-08. Spring Security validará los tokens JWT en las peticiones protegidas.
- RN-USR-09. El backend obtendrá la identidad del usuario a partir del token validado, nunca de un identificador de propietario proporcionado por el cliente.
- RN-USR-10. El backend comprobará la propiedad de todos los recursos consultados o modificados.
- RN-USR-11. El cierre de sesión eliminará la sesión del cliente e invalidará los correspondientes tokens de renovación mediante Supabase Auth.
- RN-USR-12. Los tokens de acceso previamente emitidos tendrán una validez temporal limitada por su expiración.

### Recuperación de contraseña

- RN-AUT-01. El usuario podrá solicitar el restablecimiento de su contraseña mediante correo electrónico.
- RN-AUT-02. Supabase Auth gestionará la generación, validación, caducidad y utilización de los mecanismos de recuperación.
- RN-AUT-03. Los correos se enviarán mediante Brevo SMTP conectado a Supabase Auth.
- RN-AUT-04. Las solicitudes no revelarán explícitamente si el correo pertenece a una cuenta registrada.
- RN-AUT-05. Se aplicarán límites de frecuencia para evitar abusos.
- RN-AUT-06. Los enlaces de recuperación dirigirán exclusivamente a direcciones autorizadas de Areté.
- RN-AUT-07. La aplicación proporcionará una pantalla específica para introducir y confirmar la nueva contraseña.
- RN-AUT-08. Una vez restablecida la contraseña, se cerrarán las sesiones anteriores mediante los mecanismos disponibles en Supabase Auth. Los tokens de acceso ya emitidos podrán seguir siendo válidos hasta su expiración.
- RN-AUT-09. Los errores del servicio de correo deberán gestionarse sin comprometer la seguridad de las cuentas.

## 3. Entrenamientos y rutinas

- RN-ENT-01. Se admitirán tres modalidades: fuerza, carrera continua y caminata.
- RN-ENT-02. Existirá un catálogo compartido de ejercicios de fuerza.
- RN-ENT-03. Cada rutina tendrá un nombre y al menos una actividad.
- RN-ENT-04. Una rutina podrá combinar diferentes modalidades.
- RN-ENT-05. Las actividades tendrán un orden definido.
- RN-ENT-06. Podrán registrarse entrenamientos independientes sin una rutina previa.
- RN-ENT-07. Una sesión conservará los datos realmente realizados, independientemente de los valores planificados.
- RN-ENT-08. Modificar o eliminar una rutina no alterará los entrenamientos históricos.
- RN-ENT-09. Cada sesión deberá contener al menos una actividad realizada.
- RN-ENT-10. La primera versión registrará sesiones completadas, sin persistencia de entrenamientos en curso o pausados.

### Entrenamiento de fuerza

- RN-FUE-01. Cada ejercicio realizado contendrá una o varias series.
- RN-FUE-02. Cada serie registrará las repeticiones y la carga utilizadas.
- RN-FUE-03. Las repeticiones deberán ser números enteros positivos.
- RN-FUE-04. La carga deberá ser igual o superior a cero.
- RN-FUE-05. Una carga de cero será válida para ejercicios sin peso externo.
- RN-FUE-06. Las rutinas de fuerza especificarán las series y repeticiones previstas. La carga prevista será opcional.

### Carrera continua y caminata

- RN-CAR-01. Cada actividad realizada registrará su distancia y duración.
- RN-CAR-02. Ambas magnitudes deberán ser superiores a cero.
- RN-CAR-03. El ritmo medio se calculará dividiendo la duración entre la distancia recorrida.
- RN-CAR-04. La velocidad media podrá calcularse a partir de la distancia y la duración.
- RN-CAR-05. Las actividades cardiovasculares planificadas deberán especificar al menos un objetivo de duración o distancia.
- RN-CAR-06. No se utilizarán GPS, sensores ni dispositivos externos.

## 4. Nutrición

- RN-NUT-01. Cada registro estará asociado a un usuario y una fecha.
- RN-NUT-02. Los registros se clasificarán como desayuno, comida, merienda, cena u otros.
- RN-NUT-03. Cada entrada contendrá nombre del alimento, cantidad, calorías, proteínas, carbohidratos y grasas.
- RN-NUT-04. La cantidad será positiva y podrá expresarse en gramos, mililitros o unidades.
- RN-NUT-05. Los valores nutricionales corresponderán a la cantidad efectivamente consumida.
- RN-NUT-06. Los valores nutricionales no podrán ser negativos.
- RN-NUT-07. Los totales diarios se calcularán sumando las entradas correspondientes.
- RN-NUT-08. Las modificaciones y eliminaciones actualizarán los totales.
- RN-NUT-09. No se realizarán consultas a bases de datos externas de alimentos.

## 5. Descanso

- RN-DES-01. Cada registro estará asociado a la fecha de despertar.
- RN-DES-02. Se permitirá un registro principal de sueño por fecha y usuario.
- RN-DES-03. La duración podrá introducirse directamente o calcularse mediante las fechas y horas de acostarse y despertarse.
- RN-DES-04. La duración deberá ser superior a cero y no superar las 24 horas.
- RN-DES-05. La calidad subjetiva será opcional y se expresará mediante una escala de 1 a 5.
- RN-DES-06. Las medias se calcularán exclusivamente sobre los días con registros.
- RN-DES-07. La ausencia de un registro no equivaldrá a cero horas dormidas.
- RN-DES-08. Cuando se introduzcan las horas de acostarse y despertarse, la duración calculada prevalecerá sobre cualquier valor manual.
- RN-DES-09. Se contemplarán correctamente los períodos de sueño que atraviesen la medianoche y los cambios de hora.

## 6. Progreso

- RN-PRO-01. Se permitirá un registro de peso corporal por usuario y fecha.
- RN-PRO-02. El peso deberá ser superior a cero.
- RN-PRO-03. Los registros podrán consultarse, modificarse y eliminarse.
- RN-PRO-04. La progresión de fuerza se calculará utilizando las cargas registradas para cada ejercicio.
- RN-PRO-05. La carga máxima diaria será el mayor peso registrado para un ejercicio en esa fecha.
- RN-PRO-06. Las estadísticas cardiovasculares diferenciarán carrera y caminata.
- RN-PRO-07. El ritmo medio acumulado se calculará utilizando la duración total y la distancia total.
- RN-PRO-08. Los gráficos utilizarán datos reales, sin inventar registros para fechas vacías.

## 7. Dashboard

- RN-DASH-01. El dashboard utilizará exclusivamente información del usuario autenticado.
- RN-DASH-02. Los indicadores reflejarán las modificaciones realizadas en los registros correspondientes.
- RN-DASH-03. Los apartados sin información mostrarán un estado vacío adecuado.
- RN-DASH-04. Se mostrarán los registros recientes y las estadísticas definidas en el PRD.

## 8. Restricciones funcionales

- La aplicación no proporcionará diagnósticos médicos.
- No generará recomendaciones personalizadas de entrenamiento o alimentación.
- No utilizará modelos de inteligencia artificial generativa.
- No dependerá de APIs o suscripciones adicionales de pago.
- Las operaciones de negocio se realizarán exclusivamente mediante la API REST de Areté.
- Los servicios externos deberán mantenerse dentro de sus condiciones gratuitas.

La dirección del proyecto definirá y aprobará externamente los criterios de aceptación de Jira, que deberán reflejar las reglas pertinentes, incluidos los casos límite y de aislamiento de usuarios. La elección de la estrategia y las técnicas de verificación corresponde al flujo nativo de Gentle Shell.
