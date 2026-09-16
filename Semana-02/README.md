\# Semana 2: Spring, Thymeleaf y Bootstrap



\## Tema de la semana

Spring, Thymeleaf y Bootstrap.



\## Resumen



Durante la semana 2 se estudiaron diferentes elementos utilizados en el desarrollo de aplicaciones web con Spring, Thymeleaf y Bootstrap. Los contenidos se enfocaron en la configuración del proyecto, el diseño de las vistas, el uso de archivos de idiomas, la creación de fragmentos reutilizables y la internacionalización de la aplicación.



\### 1. Propiedades, Thymeleaf y Bootstrap



Se estudió el archivo `application.properties` como parte de la configuración del proyecto. Mediante este archivo es posible definir propiedades relacionadas con el funcionamiento del servidor y otros aspectos de la aplicación.



También se introdujo Bootstrap como herramienta para facilitar el diseño de las páginas web. Bootstrap proporciona estructuras, estilos CSS, componentes y funcionalidades JavaScript que pueden incorporarse en las vistas.



Se analizó además su sistema de filas y columnas para la creación de interfaces responsivas. Bootstrap divide el ancho disponible en 12 columnas, permitiendo utilizar clases como `col-md-6` para ocupar la mitad del espacio disponible o `col-md-3` para ocupar una cuarta parte.



\### 2. Archivos de idiomas



Se estudiaron los archivos de mensajes utilizados para manejar diferentes idiomas dentro de una aplicación. Estos archivos se colocan en los recursos principales del proyecto, en la misma ubicación donde se encuentra `application.properties`.



El uso de estos archivos permite almacenar los textos mostrados por la aplicación y disponer de diferentes versiones según el idioma seleccionado. De esta manera, los textos pueden administrarse de forma independiente a las páginas HTML.



\### 3. Fragmentos y plantillas en Thymeleaf



Se estudió el uso de fragmentos en Thymeleaf como mecanismo para reutilizar secciones de una interfaz web.



Dentro del archivo `fragmentos.html` pueden definirse elementos comunes como `head`, `header` y `footer`. Posteriormente, estos fragmentos pueden incorporarse en otras páginas, como `index.html`.



Este mecanismo permite evitar la repetición de código y facilita el mantenimiento de los elementos que se utilizan en diferentes páginas de una aplicación.



\### 4. Internacionalización



Finalmente, se estudió la internacionalización de una aplicación y la configuración necesaria para permitir el cambio de idioma.



Dentro de `ProjectConfig.java` se incorporan métodos y configuraciones relacionados con el idioma de la aplicación. Entre los elementos estudiados se encuentran `localeResolver` y `localeChangeInterceptor`, utilizados para determinar el idioma de la sesión y gestionar el cambio de idioma.



La internacionalización, junto con los archivos de mensajes, permite que una aplicación pueda presentar su contenido en diferentes idiomas de acuerdo con la selección realizada por el usuario.



\## Temas estudiados



\- Configuración mediante `application.properties`.

\- Uso de Spring en aplicaciones web.

\- Integración de Thymeleaf.

\- Uso de Bootstrap.

\- Diseño responsivo mediante filas y columnas.

\- Archivos de mensajes e idiomas.

\- Fragmentos y plantillas en Thymeleaf.

\- Reutilización de `head`, `header` y `footer`.

\- Internacionalización.

\- Configuración de `ProjectConfig.java`.

\- Uso de `localeResolver`.

\- Uso de `localeChangeInterceptor`.



\## Conclusión



Los contenidos de la semana 2 permitieron conocer herramientas y mecanismos importantes para la construcción de aplicaciones web con Spring. Thymeleaf facilita la creación y reutilización de las vistas, mientras que Bootstrap proporciona recursos para mejorar la presentación y adaptar las interfaces a diferentes tamaños de pantalla. Asimismo, los archivos de mensajes y la internacionalización permiten preparar las aplicaciones para trabajar con diferentes idiomas.

