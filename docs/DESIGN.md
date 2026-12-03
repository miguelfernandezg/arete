# Areté — Design & Brand Identity

**Versión:** 1.0 (consolidada; referencias de marca actualizadas)  
**Estado:** Aprobado  
**Documentos de referencia:** PRD.md, BUSINESS-RULES.md y ARCHITECTURE.md

## 1. Identidad del producto

### Nombre

Areté. Se utilizará Arete o arete en aquellos contextos técnicos en los que el acento no sea posible o adecuado.

### Significado

El nombre procede del concepto griego ἀρετή, relacionado con la excelencia, la virtud y la realización del potencial propio. La aplicación representa la búsqueda de la excelencia física y personal mediante el entrenamiento, la alimentación, el descanso y la constancia.

### Eslogan

The Pursuit of Excellence.

### Personalidad de marca

Elegancia, disciplina, excelencia, equilibrio, fuerza, serenidad y superación personal.

## 2. Dirección artística

La identidad visual estará inspirada en la Antigua Grecia, reinterpretada mediante los principios del diseño digital contemporáneo. Se adoptará una estética neoclásica, minimalista, premium e inmersiva.

El ideal escultórico del cuerpo humano constituirá una referencia artística y simbólica, no un estándar físico obligatorio para los usuarios. La aplicación transmitirá la búsqueda del progreso individual, sin juzgar la apariencia física ni establecer comparaciones corporales entre usuarios. Se evitará una apariencia excesivamente deportiva, ornamental, teatral o museística.

## 3. Logotipo e isotipo

La referencia aprobada del logotipo principal es [logo-reference-light.png](brand-references/logo-reference-light.png). Su composición contiene una letra A de inspiración clásica con una escultura griega de busto y torso integrada, la denominación ARETÉ y el eslogan THE PURSUIT OF EXCELLENCE.

El isotipo se basará en [icon-reference-light.png](brand-references/icon-reference-light.png), que muestra exclusivamente la A con la misma escultura integrada, sin el nombre ni el eslogan. Se utilizará como icono de aplicación, favicon, acceso directo, navegación, identificación en espacios reducidos y pantallas de carga cuando proceda. El uso como icono no implica ampliar el alcance a aplicaciones nativas ni exigir instalabilidad PWA.

Ambas imágenes son referencias conceptuales aprobadas, no recursos finales de producción. Gentle Shell deberá crear los recursos definitivos de marca en alta calidad a partir de ellas, conservando la composición, la anatomía escultórica, la letra A, la identidad tipográfica y el eslogan. Se permite refinar la ejecución técnica, no sustituir ni reinterpretar sustancialmente la identidad aprobada.

El conjunto definitivo incluirá logotipo completo e isotipo para fondos claros y oscuros, versiones con fondo transparente cuando proceda, icono de aplicación, favicon y las variantes y tamaños necesarios para la interfaz. Se utilizarán formatos escalables cuando sean adecuados; el detalle escultórico podrá conservarse mediante recursos rasterizados optimizados de alta resolución si ofrece mejor resultado. Las variantes oscuras deberán mantener el volumen, la textura y el contraste de la escultura, sin inversiones automáticas que degraden su anatomía o sus sombras. El isotipo no contendrá texto ni tendrá partes recortadas. Se comprobará su legibilidad a tamaños reducidos, así como la ausencia de halos, bordes dentados y fondos incrustados no deseados. La composición deberá funcionar visualmente en ambos modos.

Los recursos finales se crearán durante el desarrollo y se ubicarán en la estructura de recursos del frontend que se determine. Las imágenes de referencia se conservarán separadas y no deberán utilizarse directamente como assets finales de producción.

## 4. Sistema cromático

| Color | Código | Uso orientativo |
|---|---|---|
| Obsidiana | #0B0B0D | Fondo oscuro |
| Carbón | #16171B | Superficies oscuras |
| Grafito | #29292D | Bordes y elevaciones |
| Ceniza | #77777D | Tonos secundarios |
| Piedra | #C9C5BD | Detalles y superficies |
| Mármol | #F5F3EF | Fondo claro |
| Blanco | #FFFFFF | Contraste e iluminación |

La profundidad visual se conseguirá mediante sombras, degradados, iluminación, transparencias y diferencias tonales. Los valores concretos podrán adaptarse para garantizar contraste y legibilidad. Los colores adicionales se reservarán para estados funcionales, como errores, advertencias y confirmaciones. No se utilizarán colores saturados como elemento predominante de la identidad.

## 5. Modos de apariencia

La aplicación dispondrá de modo oscuro y modo claro. El modo oscuro será la representación principal de la identidad artística de Areté y estará seleccionado inicialmente. El modo claro estará inspirado en el mármol blanco, las superficies limpias y las sombras suaves. Ambos modos mantendrán una identidad visual coherente. La preferencia seleccionada por el usuario deberá conservarse.

## 6. Tipografía

- Cinzel para títulos destacados, marca y elementos de carácter editorial.
- Inter para interfaz, navegación, formularios, tablas, gráficos y contenido funcional.

La tipografía clásica se utilizará de forma selectiva. Los elementos funcionales priorizarán legibilidad y claridad. Las fuentes deberán disponer de licencias compatibles con el proyecto y no requerir costes adicionales.

## 7. Esculturas e imágenes

Las esculturas griegas constituirán el principal recurso artístico de Areté. Se utilizarán representaciones de bustos clásicos, torsos escultóricos, figuras atléticas, fragmentos anatómicos de mármol y representaciones artísticas de movimiento, equilibrio y descanso.

Las imágenes tendrán tratamiento predominantemente monocromático. Se favorecerán fondos oscuros, iluminación direccional, sombras profundas y texturas de mármol. Podrán utilizarse figuras masculinas y femeninas. Las esculturas complementarán la interfaz sin dificultar la lectura ni interferir con las operaciones funcionales. Su presencia será especialmente relevante en pantallas de acceso, presentación y determinadas cabeceras. Los recursos deberán ser originales o contar con licencias compatibles con publicación y distribución.

## 8. Movimiento, animaciones y experiencia tridimensional

La aplicación incorporará modelos tridimensionales reales y animaciones interactivas desde su versión 1.0. Estos elementos constituirán una parte diferenciadora de la identidad visual de Areté.

Las animaciones transmitirán fluidez, serenidad, profundidad y sofisticación, generando la sensación de una interfaz viva que responde a las acciones del usuario.

Podrán utilizarse apariciones progresivas, transiciones suaves, desplazamientos sutiles, iluminación dinámica, microinteracciones, animaciones de gráficos, esculturas tridimensionales, cambios de perspectiva y posición, animaciones vinculadas al desplazamiento, profundidad y parallax, y reacciones sutiles al cursor o a las interacciones táctiles.

La versión 1.0 deberá incorporar al menos una composición escultórica tridimensional interactiva y una experiencia visual vinculada al desplazamiento de la página. Ambas podrán formar parte de una misma composición. No basta con imágenes estáticas para satisfacer este requisito.

Los efectos se concentrarán en puntos estratégicos, especialmente en pantallas de acceso, presentación y determinadas cabeceras. No será necesario utilizar modelos tridimensionales ni animaciones complejas en todas las pantallas. Se evitarán movimientos excesivos, repetitivos o puramente ornamentales. No deberán retrasar las operaciones habituales ni perjudicar el rendimiento o la legibilidad.

Los recursos tridimensionales se optimizarán para la web y dispositivos móviles. Se respetarán las preferencias de reducción de movimiento. Cuando un dispositivo no pueda representar adecuadamente una experiencia tridimensional, se proporcionará una alternativa estática o simplificada que preserve funcionalidad e identidad. Las tecnologías concretas se seleccionarán atendiendo a compatibilidad, rendimiento, mantenibilidad y ausencia de costes adicionales.

## 9. Interfaz de usuario

Interfaz responsive, limpia y coherente. Navegación de acceso sencillo a Dashboard, Entrenamientos, Nutrición, Descanso, Progreso y Perfil y configuración. En ordenadores se utilizará preferentemente navegación lateral; en móviles, navegación compacta adaptada al espacio disponible.

Se mantendrá una jerarquía visual clara. Tarjetas, formularios, tablas, gráficos y controles compartirán un lenguaje visual común. Espacios equilibrados, bordes discretos y sombras suaves; sin ornamentos innecesarios.

## 10. Pantallas de acceso

Inicio de sesión, registro y recuperación de contraseña tendrán una presencia especialmente destacada de la identidad de marca. Combinarán composiciones escultóricas con formularios minimalistas. Constituirán uno de los principales espacios para experiencias tridimensionales, iluminación dinámica y animaciones interactivas. El logotipo tendrá una posición relevante. Los formularios conservarán jerarquía clara y contraste suficiente. La composición se adaptará a móviles.

## 11. Dashboard

Visión general del estado y progreso del usuario, con posible cabecera tridimensional o animada inspirada en el arte escultórico griego. Los indicadores funcionales tendrán prioridad sobre la decoración. La información se organizará en torno a entrenamiento, nutrición, descanso y progreso. Se mostrarán únicamente estadísticas derivadas de registros disponibles. La estética deberá ser coherente también sin información registrada.

## 12. Pantallas funcionales

Entrenamiento, nutrición, descanso y progreso priorizarán claridad, rapidez y comprensión de datos. La identidad podrá reflejarse mediante cabeceras, iconos, detalles y fondos discretos. No se utilizarán esculturas como decoración obligatoria en cada pantalla. Las animaciones acompañarán las interacciones sin interferir con las operaciones. Los gráficos serán comprensibles en ambos modos.

## 13. Accesibilidad y experiencia de usuario

- Legibilidad y contraste suficiente.
- Navegación mediante teclado y adaptación a diferentes tamaños de pantalla.
- Estados de carga, error y ausencia de información.
- Identificación de controles interactivos e información comprensible sin depender exclusivamente del color.
- Respeto de preferencias de reducción de movimiento.
- Acceso a todas las funcionalidades independientemente de la capacidad de renderizado tridimensional.

## 14. Recursos de marca y libertad creativa

Se proporcionan únicamente dos imágenes de referencia de marca en `brand-references/`. No son assets finales y no se entregan variantes oscuras preliminares ni mockups de la interfaz. La creación de los recursos finales de marca es responsabilidad de Gentle Shell según el apartado 3. La composición, proporciones, componentes, transiciones, animaciones, iluminación y experiencia de usuario de la interfaz podrán diseñarse libremente dentro de este documento y del alcance aprobado.

El resultado deberá aspirar a la calidad visual y atención al detalle de un producto comercial premium, no de una plantilla genérica ni de un prototipo académico. Se priorizarán coherencia entre pantallas, accesibilidad, rendimiento y calidad interactiva. Las pantallas se evaluarán sobre el resultado renderizado en escritorio y móvil. No se incorporarán funcionalidades adicionales por motivos visuales.

## 15. Restricciones

- No incorporar servicios o recursos visuales de pago.
- No comprometer funcionalidad por motivos ornamentales.
- No introducir dependencias innecesarias.
- No ampliar el alcance funcional aprobado de la versión 1.0.
- No modificar la identidad de marca aprobada sin autorización.

El objetivo es construir una aplicación con identidad visual propia, apariencia comercial, experiencia inmersiva e interfaz funcional, equilibrando sofisticación visual, rendimiento y sencillez técnica.
