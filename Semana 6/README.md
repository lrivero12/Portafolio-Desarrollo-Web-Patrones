\# Semana 6 - Desarrollo de Aplicaciones Web con Hibernate



\## Resumen de la semana



Durante la Semana 6 del curso Desarrollo de Aplicaciones Web y Patrones se estudiaron y aplicaron conceptos relacionados con la persistencia de datos mediante Hibernate y su integración con Spring Boot.



Como actividad práctica se desarrolló ArbolFideWeb, una aplicación web que permite administrar información de árboles mediante operaciones CRUD, utilizando Java, Spring MVC, Spring Data JPA, Hibernate y MySQL.



\## Implementación de Hibernate



Hibernate es un framework de mapeo objeto-relacional (ORM) que permite establecer una relación entre las clases Java y las tablas de una base de datos relacional.



Durante esta semana se implementó una entidad denominada `Arbol`, utilizando anotaciones de Jakarta Persistence para definir su correspondencia con la tabla `arbol` de MySQL.



Entre los conceptos aplicados se encuentran:



\- Mapeo objeto-relacional (ORM).

\- Entidades JPA.

\- Identificadores y llaves primarias.

\- Repositorios Spring Data JPA.

\- Persistencia de información.

\- Integración de Hibernate con MySQL.



\## Desarrollo del proyecto ArbolFideWeb



Se desarrolló una aplicación web para administrar árboles, implementando las siguientes funcionalidades:



\- \*\*CREATE:\*\* registrar nuevos árboles.

\- \*\*READ:\*\* consultar los árboles almacenados.

\- \*\*UPDATE:\*\* modificar la información existente.

\- \*\*DELETE:\*\* eliminar árboles registrados.



Cada árbol contiene información como nombre común, nombre científico, especie, altura, edad, ubicación y descripción.



Adicionalmente, se implementó la posibilidad de asociar fotografías con los registros.



\## Arquitectura utilizada



La aplicación se desarrolló siguiendo el patrón Modelo-Vista-Controlador (MVC), complementado con capas de servicios y repositorios.



\- \*\*Model:\*\* representación de la entidad `Arbol`.

\- \*\*Repository:\*\* acceso y persistencia de información.

\- \*\*Service:\*\* administración de la lógica de negocio.

\- \*\*Controller:\*\* procesamiento de solicitudes HTTP.

\- \*\*View:\*\* presentación de información mediante Thymeleaf.



Esta organización permitió separar responsabilidades y facilitar el mantenimiento del código.



\## Tecnologías utilizadas



\- Java 21.

\- Spring Boot.

\- Spring MVC.

\- Hibernate ORM.

\- Spring Data JPA.

\- MySQL.

\- Thymeleaf.

\- Bootstrap.

\- Apache Maven.

\- Apache NetBeans 24.



\## Pruebas realizadas



Se realizaron pruebas funcionales para verificar:



1\. Registro de árboles.

2\. Consulta de información.

3\. Actualización de registros.

4\. Eliminación de árboles.

5\. Persistencia de información en MySQL.

6\. Carga y visualización de fotografías.

7\. Compilación y ejecución del proyecto.



Los resultados permitieron comprobar el funcionamiento de las principales características implementadas.



\## Aprendizajes adquiridos



Durante esta semana se fortalecieron los conocimientos relacionados con la integración de aplicaciones Java y bases de datos relacionales.



Uno de los aprendizajes más importantes fue comprender cómo Hibernate permite administrar la persistencia de objetos Java mediante Spring Data JPA, facilitando las operaciones de almacenamiento y recuperación de información.



Asimismo, se reforzaron los conocimientos sobre arquitectura MVC, organización del código mediante capas, desarrollo de formularios web y administración de fotografías.



\## Estructura de la Semana 6



La carpeta contiene:



\- \*\*ArbolFideWeb:\*\* proyecto desarrollado con Spring Boot y Hibernate.

\- \*\*ArbolFideWeb/README.md:\*\* instrucciones de instalación y ejecución.

\- \*\*ArbolFideWeb/arbolfide\_db.sql:\*\* script de la base de datos.

\- \*\*ArbolFideWeb/Evidencias:\*\* capturas de las pruebas realizadas.

\- \*\*Informe académico:\*\* documentación del desarrollo de la práctica.



\## Conclusión



La Semana 6 permitió aplicar de manera práctica los conocimientos relacionados con Hibernate y la persistencia de datos en aplicaciones web.



El desarrollo de ArbolFideWeb demostró cómo integrar Spring Boot, Hibernate, Spring Data JPA y MySQL para construir una aplicación funcional, organizada y capaz de administrar información mediante operaciones CRUD.



\---



\*\*Estudiante:\*\* Luis Guillermo Rivero  

\*\*Curso:\*\* Desarrollo de Aplicaciones Web y Patrones  

\*\*Universidad:\*\* Universidad Fidélitas  

\*\*Año:\*\* 2026

