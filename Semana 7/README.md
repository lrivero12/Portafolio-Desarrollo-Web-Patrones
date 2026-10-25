\# Semana 7 - Hibernate: Relación Uno a Muchos



\*\*Universidad:\*\* Universidad Fidélitas

\*\*Curso:\*\* Desarrollo de Aplicaciones Web y Patrones

\*\*Estudiante:\*\* Luis Guillermo Rivero

\*\*Año:\*\* 2026



\---



\## 1. Resumen de la semana



Durante la Semana 7 del curso Desarrollo de Aplicaciones Web y Patrones se estudiaron conceptos relacionados con las asociaciones entre entidades mediante Hibernate y Jakarta Persistence (JPA), específicamente las relaciones de uno a muchos (\*One-to-Many\*).



El material de clase utiliza como ejemplo una aplicación web que administra categorías y productos, permitiendo comprender cómo una categoría puede estar relacionada con múltiples productos dentro de una base de datos relacional.



Adicionalmente, se estudiaron aspectos relacionados con la organización de controladores mediante Spring MVC y la presentación de información utilizando Thymeleaf y componentes de Bootstrap.



\## 2. Hibernate: Asociación uno a muchos



Una relación uno a muchos se presenta cuando un registro de una entidad puede estar asociado con varios registros de otra entidad.



El ejemplo estudiado corresponde a las entidades `Categoria` y `Producto`.



En este modelo, una categoría puede contener múltiples productos, mientras que cada producto pertenece a una categoría determinada.



La asociación permite representar relaciones existentes en bases de datos relacionales mediante objetos Java, facilitando su administración dentro de una aplicación web.



\## 3. Anotación @OneToMany



Uno de los conceptos principales de la semana fue el uso de la anotación `@OneToMany`.



Esta anotación permite representar una relación de uno a muchos dentro de una entidad Java.



En el ejemplo estudiado, la entidad `Categoria` incorpora una colección de productos asociados.



```java

@OneToMany(mappedBy = "categoria")

private List<Producto> productos;

```



El atributo `mappedBy` indica que la asociación está gestionada desde el atributo `categoria` de la entidad `Producto`.



Este mecanismo permite establecer una relación bidireccional entre ambas entidades.



\## 4. Relación entre categorías y productos



La asociación entre categorías y productos constituye un ejemplo práctico del funcionamiento del mapeo objeto-relacional.



Desde la perspectiva de la base de datos, la tabla de productos contiene una clave foránea que establece su relación con la tabla de categorías.



Desde la perspectiva de Java, esta asociación se representa mediante atributos y colecciones de objetos.



Este modelo permite comprender cómo Hibernate relaciona las estructuras de una base de datos con las entidades utilizadas dentro de una aplicación.



\## 5. Controlador IndexController



Otro tema estudiado fue la creación de un controlador denominado `IndexController`.



El material explica cómo este controlador puede utilizarse para administrar consultas relacionadas con productos y categorías.



Su función consiste en recibir solicitudes HTTP, obtener la información necesaria mediante los servicios correspondientes y proporcionar los datos a las vistas.



Este enfoque permite centralizar determinadas consultas y mantener una separación organizada entre la lógica del controlador y la presentación de información.



\## 6. Organización de vistas y fragmentos HTML



Durante la semana también se estudió la organización de plantillas HTML mediante fragmentos reutilizables.



El material presenta la utilización de archivos como `fragmentos.html` y `index.html` para estructurar la información mostrada en la aplicación.



El uso de fragmentos facilita la reutilización de componentes visuales y contribuye a mantener una estructura más organizada dentro de las vistas.



\## 7. Bootstrap: Pestañas o Tabs



Se estudió el uso de Bootstrap para organizar información mediante pestañas de navegación.



Las pestañas permiten dividir el contenido de una página en diferentes secciones y facilitan la navegación entre ellas.



En el ejemplo del curso, este componente se relaciona con la presentación de categorías y productos dentro de la interfaz web.



El material también destaca la utilidad de consultar la documentación oficial de Bootstrap como referencia para implementar componentes visuales.



\## 8. Bootstrap: Tarjetas o Cards



Otro componente visual abordado durante la semana fue el uso de tarjetas de Bootstrap.



Las tarjetas permiten presentar información de manera estructurada, agrupando elementos como títulos, descripciones, imágenes y otros contenidos relacionados.



En aplicaciones comerciales, este tipo de componente resulta útil para representar productos dentro de catálogos digitales.



Su utilización contribuye a mejorar la organización visual de la información y facilita la construcción de interfaces más comprensibles para los usuarios.



\## 9. Aprendizajes adquiridos



El estudio de los materiales de la Semana 7 permitió fortalecer los conocimientos relacionados con las asociaciones entre entidades y su representación mediante Hibernate.



Se identificó la importancia de las anotaciones JPA para establecer relaciones entre objetos Java y tablas de una base de datos.



Asimismo, se reforzaron conceptos relacionados con la organización de controladores mediante Spring MVC y la construcción de interfaces utilizando componentes reutilizables.



Los contenidos estudiados proporcionan una base para desarrollar aplicaciones web que administren información relacionada entre diferentes entidades.



\## 10. Conclusión



La Semana 7 permitió ampliar los conocimientos sobre Hibernate, especialmente en lo relacionado con el mapeo de asociaciones uno a muchos.



El ejemplo de categorías y productos facilitó la comprensión de cómo las entidades Java pueden representar relaciones existentes en una base de datos relacional.



Adicionalmente, los contenidos sobre `IndexController`, fragmentos HTML y componentes de Bootstrap permitieron reconocer la importancia de combinar una adecuada organización del código con interfaces que faciliten la presentación de información.



En conjunto, estos conocimientos contribuyen al desarrollo de aplicaciones web organizadas, mantenibles y capaces de administrar datos relacionados.



\---



\*\*Nota:\*\* Durante esta semana se realizó el estudio del material teórico proporcionado en el curso. No se desarrolló un proyecto práctico adicional para incorporar al portafolio.



