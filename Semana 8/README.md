\# Semana 8 - Consultas con Spring Data JPA, JPQL y SQL



\*\*Universidad:\*\* Universidad Fidélitas  

\*\*Curso:\*\* Desarrollo de Aplicaciones Web y Patrones  

\*\*Estudiante:\*\* Luis Guillermo Rivero  

\*\*Año:\*\* 2026



\---



\## 1. Resumen de la semana



Durante la Semana 8 se estudiaron las diferentes formas de realizar consultas a bases de datos mediante Spring Data JPA e Hibernate, utilizando la arquitectura Modelo-Vista-Controlador (MVC).



Los contenidos abordados permitieron comprender cómo implementar consultas ampliadas, consultas JPQL y consultas SQL nativas, integrándolas en los repositorios, servicios, controladores y vistas HTML de una aplicación Spring Boot.



Se estudiaron los métodos de consulta derivados (\*Derived Query Methods\*), que permiten construir búsquedas mediante convenciones de nombres, así como la anotación `@Query`, utilizada para definir consultas personalizadas.



También se analizaron los mecanismos para filtrar información mediante rangos de valores, ordenar resultados y presentar los registros recuperados utilizando Thymeleaf y Bootstrap.



\## 2. Temas estudiados



\### 2.1. Consultas ampliadas mediante métodos derivados



Spring Data JPA permite generar consultas a partir de nombres de métodos definidos en los repositorios.



Entre los operadores estudiados se encuentran `Between`, `GreaterThan`, `LessThan`, `Containing`, `Like`, `And`, `Or` y `OrderBy`.



Por ejemplo, un método derivado puede recuperar registros dentro de un rango de precios y ordenarlos ascendentemente sin necesidad de escribir directamente una consulta SQL.



\### 2.2. Consultas JPQL



JPQL permite realizar consultas utilizando las entidades y atributos definidos en Java.



Mediante la anotación `@Query` es posible implementar consultas personalizadas que incluyan condiciones de búsqueda, parámetros y ordenamiento.



Esta tecnología facilita la integración de las operaciones de consulta con las entidades gestionadas mediante JPA e Hibernate.



\### 2.3. Consultas SQL nativas



También se estudiaron las consultas SQL nativas, que permiten ejecutar instrucciones directamente sobre las tablas y columnas de la base de datos.



Spring Data JPA permite definirlas mediante la anotación `@Query`, utilizando la propiedad `nativeQuery = true`.



\### 2.4. Integración mediante MVC



Las consultas se integran en la arquitectura MVC mediante las siguientes capas:



\- \*\*Repository:\*\* define las operaciones de acceso a datos.

\- \*\*Service:\*\* implementa la lógica de consulta.

\- \*\*Controller:\*\* recibe los parámetros enviados desde el navegador.

\- \*\*View:\*\* presenta los resultados mediante Thymeleaf y Bootstrap.



Esta organización permite mantener separadas las responsabilidades de cada componente.



\---



\## 3. Caso práctico #1 - Desarrollo de un CRUD completo



\*\*Valor:\*\* 15 %



Como parte de la evaluación en línea, se desarrolló un caso práctico cuyo objetivo consistía en implementar un CRUD completo sobre una tabla de base de datos, aplicando los conocimientos adquiridos entre las semanas 1 y 6.



Para esta actividad se trabajó con una tabla de bicicletas y se desarrolló una aplicación web utilizando Java, Spring Boot, Spring MVC, JPA, Hibernate, Thymeleaf y MySQL.



Se implementaron las operaciones principales de un CRUD:



\- \*\*Create:\*\* registrar bicicletas.

\- \*\*Read:\*\* consultar y listar bicicletas.

\- \*\*Update:\*\* modificar la información de bicicletas existentes.

\- \*\*Delete:\*\* eliminar registros.



La actividad permitió aplicar los conceptos de persistencia de datos, controladores, servicios, repositorios y presentación de información mediante páginas HTML.



\*\*Archivo adjunto:\*\* `Caso\_Practico\_1\_Luis\_Guillermo\_Rivero.zip.zip`



\## 4. Práctica #2 - Consultas JPQL



\*\*Valor:\*\* 5 %



La segunda actividad consistió en desarrollar una aplicación web capaz de ejecutar una consulta ampliada, JPQL o SQL sobre una tabla de base de datos, manteniendo la arquitectura MVC y la apariencia trabajada durante las semanas anteriores.



Para esta práctica se desarrolló el proyecto \*\*ConsultaBicicletas\*\*, utilizando Spring Boot, Spring Data JPA, Hibernate, MySQL, Thymeleaf y Bootstrap.



La funcionalidad principal consiste en consultar bicicletas según un rango de precios introducido por el usuario.



La consulta JPQL implementada utiliza `BETWEEN` para filtrar los registros y `ORDER BY` para ordenar los resultados de menor a mayor precio.



\### Pruebas realizadas



| Prueba | Resultado |

|---|---|

| Listado general | 8 bicicletas |

| Consulta entre ₡300.000 y ₡500.000 | 4 bicicletas |

| Consulta entre ₡800.000 y ₡900.000 | 0 bicicletas |



Las pruebas confirmaron el funcionamiento de la consulta y la presentación de los resultados mediante Thymeleaf.



\*\*Archivo adjunto:\*\* `Practica\_2\_Consulta\_JPQL\_Luis Rivero Fallas.zip`



\---



\## 5. Aprendizajes obtenidos



Durante esta semana se fortalecieron los conocimientos relacionados con la persistencia de datos y la implementación de consultas personalizadas mediante Spring Data JPA.



El desarrollo del caso práctico permitió reforzar la construcción de aplicaciones CRUD, mientras que la Práctica #2 facilitó la comprensión de las consultas JPQL parametrizadas y su integración con la arquitectura MVC.



Ambas actividades contribuyeron a consolidar los conocimientos sobre Spring Boot, Hibernate, MySQL, Thymeleaf y Bootstrap.



\## 6. Referencias



Pérez Martínez, E. (2015). \*Desarrollo de aplicaciones mediante el Framework de Spring\*. RA-MA Editorial. https://elibro.net/es/ereader/ufidelitas/107207?page=1



Spring. (s. f.). \*Spring Data JPA reference documentation\*. https://docs.spring.io/spring-data/jpa/reference/



Universidad Fidélitas. (2026). \*Material del curso: Semana 8. Consultas en repository, service, controller y HTML\* \[Material didáctico de clase].

