\# Semana 10 — Seguridad usando tablas de bases de datos



\*\*Curso:\*\* Desarrollo de Aplicaciones Web y Patrones  

\*\*Universidad:\*\* Universidad Fidélitas  

\*\*Modalidad:\*\* Virtual  

\*\*Actividad:\*\* Estudio del material teórico de la Semana 10



\## 1. Descripción general



Durante la Semana 10 se estudió el tema de la seguridad en aplicaciones web mediante el uso de tablas de bases de datos, específicamente los mecanismos de autenticación y autorización de usuarios utilizando Spring Security.



El material explica cómo sustituir la administración de usuarios almacenados en memoria por un sistema basado en una base de datos, permitiendo mantener la información de los usuarios, sus contraseñas y sus roles de manera persistente.



También se analiza cómo administrar las rutas y los permisos de acceso mediante tablas, facilitando la configuración de la seguridad de una aplicación web.



\## 2. Autenticación de usuarios mediante tablas



La autenticación consiste en verificar la identidad de una persona que intenta ingresar a una aplicación.



El material explica que utilizar una base de datos para almacenar usuarios ofrece diferentes ventajas frente a la autenticación basada en usuarios definidos en memoria.



Entre sus principales beneficios se encuentran:



\- \*\*Persistencia:\*\* los usuarios y sus roles permanecen almacenados aunque la aplicación se reinicie.

\- \*\*Escalabilidad:\*\* permite administrar grandes cantidades de usuarios.

\- \*\*Manejabilidad:\*\* facilita agregar, modificar y administrar cuentas y roles.

\- \*\*Seguridad:\*\* permite aprovechar los mecanismos de protección de la base de datos y Spring Security.

\- \*\*Flexibilidad:\*\* facilita almacenar información adicional y establecer relaciones entre usuarios y roles.



\## 3. Entidades Usuario y Rol



Para implementar la autenticación mediante tablas, el material presenta las clases `Usuario.java` y `Rol.java`, ubicadas en el paquete `domain`.



La entidad `Usuario` representa la información de las personas registradas en el sistema, mientras que `Rol` representa los permisos o perfiles asociados con dichas personas.



Se explica el uso de las anotaciones de JPA `@ManyToMany` y `@JoinTable` para establecer una relación de muchos a muchos entre usuarios y roles.



La tabla intermedia `usuario\_rol` permite asociar diferentes roles con un mismo usuario y relacionar un rol con múltiples usuarios.



\## 4. Repositorio de usuarios



El material presenta la interfaz `UsuarioRepository.java`, ubicada en el paquete `repository`.



Esta interfaz permite consultar los registros almacenados en la base de datos mediante Spring Data JPA.



Se destaca el método `findByUsernameAndActivoTrue`, utilizado para localizar usuarios por su nombre de usuario y comprobar que su cuenta se encuentre activa.



Este mecanismo permite integrar la información persistente con el proceso de autenticación.



\## 5. Implementación de UserDetailsService



Uno de los componentes principales estudiados fue la clase `UsuarioDetailsService`, encargada de conectar la información de los usuarios almacenados en la base de datos con Spring Security.



Esta clase implementa la interfaz `UserDetailsService` y utiliza el método `loadUserByUsername(String username)`.



Su funcionamiento comprende las siguientes etapas:



1\. Spring Security recibe una solicitud de autenticación.

2\. Se consulta el usuario mediante `UsuarioRepository`.

3\. Se recupera la información del usuario activo.

4\. Los roles almacenados se convierten en autoridades reconocidas por Spring Security.

5\. Se construye un objeto `UserDetails`.

6\. Spring Security utiliza esa información para continuar con la autenticación y comprobar los permisos correspondientes.



Este componente permite reemplazar la autenticación basada en usuarios definidos directamente en el código por un mecanismo conectado con la base de datos.



\## 6. Configuración de la autenticación



El material explica la modificación de la configuración de seguridad para que los usuarios se obtengan desde las tablas correspondientes.



Se presenta el método `configurerGlobal`, encargado de utilizar la información almacenada en la base de datos.



Con este cambio, ya no es necesario mantener las cuentas de usuario definidas manualmente en la configuración de la aplicación.



También se presenta una actualización de la plantilla `plantilla.html` para mostrar la imagen del usuario autenticado.



\## 7. Autorización mediante tablas de bases de datos



La autorización determina a qué recursos puede acceder un usuario después de autenticarse.



Durante esta semana se estudió la posibilidad de almacenar las rutas y los roles requeridos en tablas, en lugar de mantener estas reglas directamente en el código fuente.



Entre las ventajas explicadas se encuentran:



\- \*\*Flexibilidad:\*\* facilita modificar las reglas de acceso desde la base de datos.

\- \*\*Mantenibilidad:\*\* centraliza la administración de permisos.

\- \*\*Escalabilidad:\*\* permite organizar numerosas rutas y roles.

\- \*\*Auditoría:\*\* facilita el seguimiento de las modificaciones realizadas sobre los permisos, cuando se implementan mecanismos de registro.



Este enfoque permite administrar las reglas de acceso de manera más organizada.



\## 8. Componentes para la autorización



El material presenta diferentes clases e interfaces utilizadas para implementar la autorización mediante tablas:



\*\*Ruta.java:\*\* entidad encargada de representar las rutas del sistema y los roles requeridos para acceder a ellas.



\*\*RutaRepository.java:\*\* interfaz utilizada para consultar la información de las rutas almacenadas en la base de datos.



\*\*RutaService.java:\*\* servicio encargado de recuperar la información de las rutas y facilitar su utilización dentro de la aplicación.



\*\*SecurityConfig.java:\*\* clase de configuración de seguridad en la que se modifica el método `securityFilterChain` para incorporar las reglas de autorización.



La integración de estos componentes permite establecer una relación entre las rutas de la aplicación, los roles y los mecanismos de seguridad.



\## 9. Aprendizajes obtenidos



El estudio de la Semana 10 permitió comprender la importancia de utilizar mecanismos de autenticación y autorización respaldados por bases de datos.



También permitió reforzar los conocimientos sobre Spring Security, Spring Data JPA, Hibernate, las relaciones entre entidades y la configuración de permisos de acceso.



Uno de los principales aprendizajes fue comprender que la autenticación y la autorización son procesos diferentes, pero complementarios.



Mientras que la autenticación verifica la identidad del usuario, la autorización determina las operaciones y los recursos a los que puede acceder.



\## 10. Conclusión



El contenido estudiado durante la Semana 10 permitió ampliar los conocimientos sobre la implementación de mecanismos de seguridad en aplicaciones web desarrolladas con Spring Boot.



La utilización de tablas para administrar usuarios, roles y rutas representa una alternativa que favorece la persistencia de información, la organización de permisos y la mantenibilidad de las aplicaciones.



Asimismo, el estudio de componentes como `UsuarioRepository`, `UsuarioDetailsService`, `RutaRepository`, `RutaService` y `SecurityConfig` permitió comprender cómo se integran las diferentes capas de una aplicación para gestionar la seguridad.



Estos conocimientos son relevantes para el desarrollo de aplicaciones web que requieren controlar el acceso a información y funcionalidades según los permisos de cada usuario.



\## 11. Material de referencia



Universidad Fidélitas. (2026). \*Desarrollo de aplicaciones web y patrones: Semana 10. Seguridad usando tablas de bases de datos\* \[Material didáctico del curso]. Universidad Fidélitas.



\*\*Nota:\*\* Durante esta semana se realizó el estudio del material proporcionado por la universidad. No se desarrolló una práctica de programación adicional para el portafolio.

