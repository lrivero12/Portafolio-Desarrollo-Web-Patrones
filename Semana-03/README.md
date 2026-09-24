\# Semana 3: Hibernate



\## Tema de la semana

Hibernate.



\## Resumen



Durante la semana 3 se estudiaron conceptos relacionados con Hibernate, JPA, MySQL y la implementación del modelo MVC dentro de una aplicación web desarrollada con Spring. Los contenidos mostraron cómo conectar la aplicación con una base de datos y cómo organizar sus diferentes componentes mediante entidades, repositorios, servicios, controladores y vistas.



\### 1. MySQL y MySQL Workbench



Se estudió la incorporación de MySQL dentro de la arquitectura de una aplicación Spring. Mediante MySQL Workbench se puede administrar la base de datos utilizada por el proyecto y ejecutar los scripts necesarios para crear el esquema y sus respectivas tablas.



El material utiliza una base de datos denominada `techshop` y muestra la ejecución del archivo `creaTablas.sql` desde MySQL Workbench.



También se analizó la incorporación de las dependencias necesarias dentro de `pom.xml` para utilizar MySQL e Hibernate mediante JPA.



La conexión con la base de datos se configura mediante el archivo `application.properties`, donde se establecen los parámetros necesarios para que la aplicación pueda comunicarse con MySQL.



\### 2. Hibernate, JPA y entidades



Se estudió la forma en que las tablas de una base de datos pueden representarse mediante clases Java.



Dentro del paquete `domain` se crean las entidades encargadas de mapear las tablas de la base de datos. Como ejemplo se utiliza la clase `Categoria.java`, encargada de representar la tabla `categoria`.



Entre las anotaciones estudiadas para las entidades se encuentran:



\- `@Entity`

\- `@Table`

\- `@Id`

\- `@GeneratedValue`

\- `@Column`



También se observa la implementación de la interfaz `Serializable`.



Estas herramientas permiten establecer la correspondencia entre los objetos utilizados por la aplicación y la información almacenada en la base de datos.



\### 3. Repository y acceso a datos



Dentro del modelo MVC se estudió la creación del paquete `repository`, destinado a contener las interfaces utilizadas para acceder a los datos.



Como ejemplo se utiliza `CategoriaRepository.java`, una interfaz que hereda de `JpaRepository`.



El repositorio trabaja con objetos de tipo `Categoria` y utiliza un identificador de tipo `Long`. De esta manera se facilita la realización de operaciones sobre los registros almacenados en la base de datos.



\### 4. Capa Service



Se estudió la creación del paquete `service`, donde se ubican las clases encargadas de manejar los servicios y parte de la lógica utilizada por la aplicación.



El material utiliza `CategoriaService.java` y presenta el método `getCategorias`, que permite obtener las categorías almacenadas.



Entre las anotaciones observadas en esta capa se encuentran:



\- `@Service`

\- `@Autowired`

\- `@Override`

\- `@Transactional`



La capa Service funciona como intermediaria entre los controladores y los repositorios encargados del acceso a los datos.



\### 5. Controller y rutas



También se estudió la capa Controller del modelo MVC. Dentro del paquete `controller` se crean los controladores encargados de atender las rutas solicitadas desde las diferentes vistas.



Como ejemplo se utiliza `CategoriaController`, que trabaja con `CategoriaService` para obtener la información relacionada con las categorías.



Entre las anotaciones utilizadas se encuentran:



\- `@Controller`

\- `@RequestMapping`

\- `@GetMapping`



Las rutas permiten relacionar las solicitudes realizadas desde el navegador con los métodos correspondientes dentro del controlador.



\### 6. Modelo MVC



Durante la semana se analizó la organización de la aplicación mediante el modelo MVC.



La estructura presentada relaciona diferentes componentes:



`Vistas HTML -> CategoriaController -> CategoriaService -> CategoriaRepository -> Categoria -> MySQL`



Las vistas corresponden a la capa de presentación, mientras que los controladores y servicios participan en el procesamiento de la aplicación y los repositorios y entidades permiten trabajar con los datos almacenados en MySQL.



Esta separación facilita la organización del proyecto y permite distribuir las responsabilidades entre diferentes componentes.



\### 7. Vistas y fragmentos



Finalmente, se estudiaron las vistas HTML relacionadas con el manejo de categorías.



Dentro de `templates` se utiliza un directorio denominado `categoria`, donde se almacenan las vistas correspondientes.



También se emplean fragmentos para reutilizar partes de las páginas HTML. Entre las funcionalidades mostradas se encuentran el listado, agregar, editar y confirmar la eliminación de categorías.



El uso de fragmentos permite reutilizar componentes de la interfaz y mantener una estructura más organizada en las diferentes vistas.



\## Temas estudiados



\- Hibernate.

\- JPA.

\- MySQL.

\- MySQL Workbench.

\- Configuración de `pom.xml`.

\- Configuración de `application.properties`.

\- Modelo MVC.

\- Entidades.

\- Mapeo objeto-relacional.

\- `Categoria.java`.

\- Anotaciones de entidades.

\- Repository.

\- `JpaRepository`.

\- Service.

\- Controller.

\- Rutas.

\- Vistas HTML.

\- Fragmentos.

\- Conexión entre Spring y MySQL.



\## Conclusión



Los contenidos de la semana 3 permitieron comprender cómo una aplicación desarrollada con Spring puede interactuar con una base de datos MySQL mediante Hibernate y JPA. El uso de entidades permite representar las tablas mediante objetos Java, mientras que los repositorios facilitan el acceso a los datos. Además, la organización mediante el modelo MVC distribuye las responsabilidades entre las vistas, controladores, servicios y componentes de acceso a datos, permitiendo desarrollar aplicaciones con una estructura más organizada y mantenible.

