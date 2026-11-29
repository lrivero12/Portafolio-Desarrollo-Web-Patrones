\# Semana 12 — Carrito de compras y facturación



\*\*Universidad:\*\* Universidad Fidélitas  

\*\*Curso:\*\* Desarrollo de Aplicaciones Web y Patrones  

\*\*Estudiante:\*\* Luis Guillermo Rivero  

\*\*Actividad:\*\* Estudio del material teórico de la Semana 12



\## 1. Descripción general



Durante la Semana 12 se estudiaron los fundamentos y componentes necesarios para implementar un carrito de compras en una aplicación web desarrollada con Spring Boot.



El contenido se organizó en cuatro materiales didácticos que abordan la creación de las clases relacionadas con las ventas y facturas, los repositorios para acceder a la información almacenada, los servicios encargados de gestionar la lógica de negocio, los controladores y las interfaces gráficas utilizadas por los clientes.



Estos conocimientos permiten comprender cómo se integran las diferentes capas de una aplicación web para gestionar un proceso de compra, desde la selección de productos hasta la generación de una factura.



\## 2. Carrito de compras



El carrito de compras es un componente fundamental de las aplicaciones de comercio electrónico, debido a que permite a los usuarios seleccionar y organizar los productos que desean adquirir antes de finalizar una compra.



Entre las principales funcionalidades estudiadas se encuentran:



\- Agregar productos al carrito de compras.

\- Consultar los productos seleccionados.

\- Modificar las cantidades de los productos.

\- Eliminar productos del carrito.

\- Calcular subtotales y montos totales.

\- Verificar la disponibilidad de productos.

\- Procesar una compra.

\- Generar una factura.

\- Actualizar las existencias de los productos.



El carrito representa un punto de integración entre la interfaz gráfica, la lógica de negocio y la persistencia de datos.



\## 3. Factura, venta e ítem



El primer material de la semana aborda las clases del dominio y los repositorios necesarios para representar las operaciones comerciales dentro de una aplicación web.



\### 3.1 Venta.java



Se estudió la clase `Venta.java`, utilizada para representar los detalles de los productos adquiridos durante una transacción comercial.



Esta entidad permite relacionar los productos vendidos con sus respectivas facturas, cantidades y precios.



Su utilización facilita el almacenamiento de información detallada sobre las operaciones comerciales realizadas.



\### 3.2 EstadoFactura.java



Se presentó la enumeración `EstadoFactura.java`, cuya finalidad es representar los diferentes estados que puede tener una factura dentro del sistema.



El uso de enumeraciones permite establecer valores definidos para los estados de una entidad, evitando inconsistencias y facilitando la aplicación de reglas de negocio.



\### 3.3 Factura.java



Se estudió la clase `Factura.java`, encargada de representar la información general de una compra realizada por un usuario.



Esta entidad permite relacionar la transacción con el usuario correspondiente y conservar información relacionada con la fecha, el monto y el estado de la factura.



La factura constituye un registro de la operación comercial efectuada dentro del sistema.



\### 3.4 Item.java



Se presentó la clase `Item.java`, utilizada para representar los productos incorporados temporalmente al carrito de compras.



Esta clase permite manejar información como el producto seleccionado, la cantidad solicitada y el cálculo del subtotal correspondiente.



A diferencia de los registros definitivos de una venta, los ítems representan los productos seleccionados antes de finalizar la compra.



\### 3.5 FacturaRepository.java



Se estudió la interfaz `FacturaRepository.java`, encargada de facilitar el acceso a la información de las facturas mediante Spring Data JPA.



El material presenta consultas que permiten recuperar una factura junto con información relacionada con el usuario, las ventas y los productos correspondientes.



\### 3.6 VentaRepository.java



Se presentó la interfaz `VentaRepository.java`, utilizada para realizar operaciones de persistencia relacionadas con los registros de ventas.



Mediante las funcionalidades proporcionadas por `JpaRepository`, es posible simplificar las operaciones de almacenamiento y consulta de información.



\## 4. CarritoService.java y lógica de negocio



El segundo material se centra en la capa de servicios, particularmente en la clase `CarritoService.java`.



Esta clase contiene la lógica de negocio necesaria para administrar los productos seleccionados y procesar las operaciones relacionadas con el carrito de compras.



\### 4.1 Administración del carrito mediante sesiones



Se estudió el uso de sesiones HTTP para conservar temporalmente los productos seleccionados por el usuario durante su navegación por la aplicación.



El manejo de sesiones permite recuperar y actualizar el contenido del carrito sin perder la información cada vez que se realiza una nueva solicitud al servidor.



\### 4.2 Incorporación de productos



El material presenta la lógica necesaria para agregar productos al carrito de compras.



Este procedimiento contempla la búsqueda del producto, la comprobación de su disponibilidad y la actualización de la cantidad cuando el producto ya se encuentra dentro del carrito.



La validación de existencias permite evitar que el usuario solicite cantidades superiores a las disponibles.



\### 4.3 Modificación y eliminación de productos



Se analizaron los métodos utilizados para actualizar las cantidades de los productos seleccionados y eliminar aquellos que el usuario ya no desea adquirir.



Estas operaciones permiten mantener actualizado el contenido del carrito antes de confirmar una compra.



\### 4.4 Cálculo del total



Se estudió el cálculo del monto total del carrito a partir de los precios y cantidades de los productos seleccionados.



El subtotal de cada producto se obtiene multiplicando su precio unitario por la cantidad solicitada.



Posteriormente, la suma de los subtotales permite determinar el monto total de la compra.



\### 4.5 Procesamiento de la compra



El material presenta la lógica necesaria para transformar los productos almacenados temporalmente en el carrito en registros definitivos de una operación comercial.



Este proceso contempla la generación de una factura, el almacenamiento de los detalles de venta y la actualización de las existencias de los productos.



También se estudió el manejo transaccional de las operaciones, cuya finalidad es mantener la consistencia de la información durante el procesamiento de una compra.



\### 4.6 FacturaService.java



Se presentó la clase `FacturaService.java`, utilizada para gestionar operaciones relacionadas con las facturas.



Este servicio permite recuperar la información necesaria para consultar y presentar los detalles de una compra realizada.



La separación entre los servicios del carrito y de facturación contribuye a mantener una estructura organizada dentro de la aplicación.



\## 5. CarritoController.java



El tercer material aborda la implementación de la clase `CarritoController.java`, encargada de conectar las solicitudes realizadas desde la interfaz web con la lógica de negocio del carrito.



\### 5.1 Visualización del carrito



Se estudió el procedimiento mediante el cual el controlador recupera los productos almacenados en la sesión y los incorpora al modelo utilizado por la vista.



También se presenta el cálculo del total para mostrar al usuario el monto correspondiente a los productos seleccionados.



\### 5.2 Agregar productos



El controlador recibe el identificador del producto seleccionado y delega su procesamiento a `CarritoService`.



Posteriormente, actualiza el contenido de la sesión y devuelve la información necesaria para reflejar los cambios en la interfaz gráfica.



\### 5.3 Eliminar productos



Se analizó el mecanismo mediante el cual el controlador recibe el identificador de un producto y solicita al servicio su eliminación del carrito.



Una vez completada la operación, se actualiza la información almacenada en la sesión.



\### 5.4 Modificar cantidades



El material presenta los métodos utilizados para recuperar un ítem específico y mostrar una interfaz que permita modificar su cantidad.



El controlador recibe la nueva cantidad y delega al servicio las validaciones correspondientes.



\### 5.5 Procesamiento de la facturación



Se estudió el procedimiento utilizado para finalizar una compra, incluyendo la identificación del usuario autenticado mediante Spring Security.



El controlador delega el procesamiento de la transacción al servicio correspondiente y, cuando la compra se completa correctamente, limpia el carrito almacenado en la sesión.



Posteriormente, redirige al usuario hacia la visualización de la factura.



\### 5.6 Manejo de errores



El material también presenta mecanismos para controlar excepciones durante las operaciones del carrito.



Estos mecanismos permiten comunicar situaciones como productos inexistentes, cantidades incorrectas o existencias insuficientes, evitando que los errores interrumpan inesperadamente la navegación.



\## 6. Interfaces gráficas del carrito de compras



El cuarto material explica la integración de las funcionalidades del carrito con las plantillas HTML y los recursos utilizados en la interfaz web.



\### 6.1 Organización de las plantillas



Se presentó la creación de una carpeta denominada `carrito` dentro del directorio `templates`.



Esta carpeta permite organizar las vistas correspondientes a las funcionalidades del carrito de compras.



Entre los archivos estudiados se encuentran:



\- `fragmentos.html`: contiene componentes reutilizables de la interfaz.

\- `listado.html`: permite presentar los productos incorporados al carrito.

\- `modifica.html`: contiene la estructura necesaria para modificar un ítem.



\### 6.2 Utilización de Thymeleaf



Se estudió la integración de Thymeleaf para presentar dinámicamente la información proporcionada por los controladores.



Mediante las plantillas y los fragmentos reutilizables, es posible mostrar los productos seleccionados, sus cantidades, precios y montos correspondientes.



La reutilización de fragmentos facilita el mantenimiento del código HTML y contribuye a conservar una estructura visual consistente.



\### 6.3 Incorporación de JavaScript



El material presenta modificaciones en el archivo `rutinas.js`, particularmente la incorporación de la función `addCart`.



Esta función permite gestionar la interacción del usuario al agregar productos al carrito y actualizar componentes de la interfaz.



La integración de JavaScript permite proporcionar una experiencia de navegación más dinámica.



\### 6.4 Estilos y reglas de impresión



Se estudiaron las reglas de estilo necesarias para adaptar la presentación de información cuando se requiere imprimir un documento.



Estas reglas permiten organizar los elementos visuales y controlar cuáles componentes deben aparecer en la versión impresa.



\### 6.5 Seguridad de las solicitudes



El material presenta la incorporación de etiquetas de seguridad en el archivo `general/fragmentos.html`.



Estas etiquetas permiten disponer de la información necesaria para integrar la protección CSRF de Spring Security con las solicitudes realizadas desde la interfaz web.



También se estudió la modificación del tipo de botón en `consultas/fragmentos.html`, utilizando `type="button"` para controlar su comportamiento dentro de los formularios.



\## 7. Relación con la arquitectura MVC



Los contenidos de la Semana 12 permiten comprender la integración de las diferentes capas de una aplicación web basada en el patrón Modelo-Vista-Controlador.



\### Modelo



Está representado por las clases `Factura`, `Venta`, `Item` y `EstadoFactura`, que permiten organizar la información relacionada con los procesos comerciales.



\### Repositorios



Las interfaces `FacturaRepository` y `VentaRepository` facilitan las operaciones de acceso y persistencia de datos.



\### Servicios



Las clases `CarritoService` y `FacturaService` contienen la lógica de negocio necesaria para administrar el carrito y gestionar las facturas.



\### Controlador



La clase `CarritoController` recibe las solicitudes HTTP, coordina las operaciones con los servicios y proporciona información a las vistas.



\### Vista



Las plantillas HTML, los fragmentos de Thymeleaf y los recursos JavaScript permiten presentar la información e interactuar con las funcionalidades del carrito.



Esta separación de responsabilidades facilita la organización, escalabilidad y mantenimiento de la aplicación.



\## 8. Tecnologías estudiadas



Durante esta semana se reforzaron conocimientos relacionados con las siguientes tecnologías:



| Tecnología | Aplicación |

|---|---|

| Java | Desarrollo de clases y lógica de negocio. |

| Spring Boot | Integración de los componentes de la aplicación web. |

| Spring MVC | Gestión de solicitudes HTTP y controladores. |

| Spring Data JPA | Acceso y persistencia de información. |

| Hibernate | Mapeo objeto-relacional de las entidades. |

| Thymeleaf | Generación de vistas HTML dinámicas. |

| Spring Security | Autenticación y protección de solicitudes. |

| JavaScript | Interacción dinámica con el carrito. |

| HTML y CSS | Estructura, presentación e impresión de información. |

| MySQL | Almacenamiento de facturas, ventas y productos. |

| HTTP Session | Almacenamiento temporal del carrito de compras. |



\## 9. Aprendizajes obtenidos



El estudio de los materiales de la Semana 12 permitió comprender el funcionamiento de un carrito de compras y su importancia dentro de las aplicaciones de comercio electrónico.



Se reforzaron los conocimientos relacionados con la creación de entidades, la utilización de repositorios, el desarrollo de servicios y la implementación de controladores.



Asimismo, se analizó la importancia de utilizar sesiones HTTP para conservar temporalmente la información de los productos seleccionados por el usuario.



Otro aprendizaje relevante fue comprender la relación entre los procesos de facturación, el registro de ventas y la actualización de las existencias de productos.



También se identificó la importancia de las validaciones, el manejo de excepciones, las transacciones y los mecanismos de seguridad para mantener la consistencia de la información.



Finalmente, se estudió la integración de Thymeleaf y JavaScript para desarrollar interfaces dinámicas que faciliten la interacción entre el usuario y las funcionalidades de la aplicación.



\## 10. Conclusión



Los contenidos de la Semana 12 permitieron profundizar en los mecanismos necesarios para gestionar procesos comerciales dentro de una aplicación web desarrollada con Spring Boot.



El estudio del carrito de compras permitió comprender cómo las entidades, los repositorios, los servicios, los controladores y las vistas trabajan conjuntamente para gestionar la selección de productos y el procesamiento de una compra.



Además, se reconoció la importancia de implementar mecanismos de validación, seguridad y control transaccional para garantizar la consistencia de la información.



Estos conocimientos constituyen una base importante para el desarrollo de aplicaciones web orientadas al comercio electrónico y otros sistemas que requieren gestionar operaciones comerciales.



\## 11. Referencias bibliográficas



Universidad Fidélitas. (2026a). \*Desarrollo de aplicaciones web y patrones: Semana 12, V.01. Factura, venta e ítem\* \[Material didáctico del curso].



Universidad Fidélitas. (2026b). \*Desarrollo de aplicaciones web y patrones: Semana 12, V.02. CarritoService.java\* \[Material didáctico del curso].



Universidad Fidélitas. (2026c). \*Desarrollo de aplicaciones web y patrones: Semana 12, V.03. CarritoController.java\* \[Material didáctico del curso].



Universidad Fidélitas. (2026d). \*Desarrollo de aplicaciones web y patrones: Semana 12, V.04. HTMLs\* \[Material didáctico del curso].



\---



\*\*Nota:\*\* Durante esta semana se realizó el estudio de los cuatro materiales proporcionados por la Universidad Fidélitas. No se desarrolló una práctica de programación adicional para el portafolio.

