\# Semana 4: Ventanas Modales



\## Tema de la semana



Ventanas Modales.



\## Resumen



Durante la semana 4 se estudió la implementación de ventanas modales y operaciones CRUD dentro de una aplicación web desarrollada con Spring, Thymeleaf y Bootstrap. El ejercicio continúa trabajando con las categorías de la aplicación TechShop e incorpora funcionalidades para agregar, modificar y eliminar información.



\### 1. Firebase Storage



Se estudió la utilización de Firebase Storage para almacenar las imágenes utilizadas por la aplicación.



El procedimiento presentado incluye la creación de un proyecto en Firebase, la habilitación de Storage y la configuración necesaria para integrar este servicio con el proyecto desarrollado en Spring.



También se mostró la generación de una clave privada y la incorporación de las propiedades necesarias para establecer la conexión con Firebase.



\### 2. Operaciones CRUD



Se ampliaron las funcionalidades de `CategoriaService` para implementar las operaciones necesarias sobre las categorías.



Estas operaciones permiten consultar, guardar, modificar y eliminar registros, utilizando la capa de servicio como intermediaria entre el controlador y el repositorio.



\### 3. CategoriaController



Se modificó `CategoriaController` para incorporar nuevas rutas destinadas a las operaciones sobre las categorías.



Entre las funcionalidades estudiadas se encuentran:



\- Guardar una categoría.

\- Modificar una categoría.

\- Eliminar una categoría.

\- Procesar imágenes asociadas con las categorías.



El controlador recibe las solicitudes realizadas desde las vistas y utiliza los servicios correspondientes para procesar la información.



\### 4. Ventanas modales



Uno de los principales temas estudiados durante la semana fue el uso de ventanas modales.



Una ventana modal permite mostrar formularios o mensajes sobre la página actual sin necesidad de abandonar completamente la vista en la que se encuentra el usuario.



En el ejercicio se utilizan ventanas modales para facilitar operaciones relacionadas con las categorías, especialmente el registro de nueva información y la confirmación de determinadas acciones.



\### 5. JavaScript y rutinas.js



También se incorporó un archivo denominado `rutinas.js`.



Este archivo contiene funciones JavaScript utilizadas por las vistas para ejecutar determinadas acciones relacionadas con la interfaz y las ventanas utilizadas por el sistema.



Posteriormente, el archivo JavaScript se incorpora dentro de la plantilla correspondiente para que sus funciones estén disponibles en las páginas de la aplicación.



\### 6. Vistas con Thymeleaf



Se modificaron y crearon diferentes vistas HTML utilizando Thymeleaf.



Entre los archivos estudiados se encuentran:



\- `listado.html`

\- `modifica.html`

\- `fragmentos.html`



`listado.html` permite visualizar las categorías registradas, mientras que `modifica.html` contiene los elementos necesarios para modificar la información de una categoría.



El archivo `fragmentos.html` permite reutilizar componentes HTML dentro de diferentes páginas de la aplicación.



\### 7. Integración del CRUD de categorías



Al finalizar el ejercicio se integraron las diferentes capas de la aplicación para permitir administrar las categorías.



El flujo general puede representarse de la siguiente manera:



Vista HTML - > CategoriaController -> CategoriaService -> CategoriaRepository -> Base de datos



Adicionalmente, Firebase Storage se utiliza para el manejo de las imágenes relacionadas con las categorías.



\## Temas estudiados



\- Ventanas modales.

\- Bootstrap.

\- Spring.

\- Thymeleaf.

\- Firebase.

\- Firebase Storage.

\- Operaciones CRUD.

\- CategoriaService.

\- CategoriaController.

\- Rutas del controlador.

\- Manejo de imágenes.

\- JavaScript.

\- rutinas.js.

\- Fragmentos HTML.

\- listado.html.

\- modifica.html.

\- Integración entre vistas, controladores, servicios y repositorios.



\## Conclusión



Los contenidos de la semana 4 permitieron ampliar las funcionalidades de una aplicación web mediante la implementación de operaciones CRUD y ventanas modales. La integración de Spring, Thymeleaf, Bootstrap y JavaScript permite construir interfaces más dinámicas para administrar la información. Asimismo, Firebase Storage proporciona un mecanismo para almacenar las imágenes utilizadas por la aplicación. El ejercicio permitió observar cómo las diferentes capas del modelo MVC trabajan conjuntamente para implementar las operaciones de agregar, consultar, modificar y eliminar categorías.

