# ArbolFideWeb
## Práctica #1: Desarrollo de programas web que utilizan Hibernate

### Universidad Fidélitas
**Curso:** Desarrollo de Aplicaciones Web y Patrones  
**Estudiante:** Luis Guillermo Rivero  
**Año:** 2026  

---

## 1. Descripción del proyecto

ArbolFideWeb es una aplicación web desarrollada utilizando Java,
Spring Boot, Spring MVC, Hibernate, Spring Data JPA, Thymeleaf,
Bootstrap y MySQL.

El propósito del proyecto es implementar un sistema de administración
de árboles que permita registrar, consultar, actualizar y eliminar
información mediante una interfaz web.

La aplicación utiliza Hibernate para gestionar la persistencia de
datos y establecer la comunicación entre las entidades Java y la
base de datos MySQL.

Adicionalmente, permite asociar fotografías con los árboles
registrados, almacenando los archivos en una carpeta local y
conservando sus rutas en la base de datos.

---

## 2. Objetivo general

Desarrollar una aplicación web utilizando Java, Spring Boot,
Hibernate y MySQL que permita administrar información de árboles
mediante operaciones CRUD, aplicando conceptos de persistencia
de datos y arquitectura Modelo-Vista-Controlador (MVC).

---

## 3. Tecnologías utilizadas

- Java 21
- Spring Boot
- Spring MVC
- Hibernate ORM
- Spring Data JPA
- MySQL
- Thymeleaf
- Bootstrap
- Apache Maven
- Apache NetBeans 24

---

## 4. Funcionalidades principales

### Registro de árboles

Permite registrar nuevos árboles mediante un formulario web.

Los datos administrados incluyen:

- Nombre común.
- Nombre científico.
- Especie.
- Altura.
- Edad.
- Ubicación.
- Descripción.
- Fotografía.

### Consulta de árboles

Permite visualizar los árboles registrados mediante una tabla
que presenta sus características principales.

### Actualización de árboles

Permite modificar la información de los árboles existentes.

Si no se selecciona una nueva fotografía durante la edición,
se conserva la imagen previamente registrada.

### Eliminación de árboles

Permite eliminar árboles almacenados en la base de datos.

El sistema también intenta eliminar la fotografía asociada
cuando corresponde.

### Administración de fotografías

Permite cargar y visualizar fotografías en los formatos:

- JPG/JPEG
- PNG
- WebP

El tamaño máximo permitido es de 10 MB.

Las fotografías se almacenan en la carpeta `uploads`.

---

## 5. Arquitectura del proyecto

La aplicación utiliza una arquitectura basada en el patrón
Modelo-Vista-Controlador (MVC).

### Modelo

Contiene la entidad Java que representa la información
de los árboles.

Archivo principal:

`Arbol.java`

### Vista

Contiene las plantillas HTML utilizadas para presentar
la información al usuario.

Archivos principales:

- `listar.html`
- `formulario.html`

### Controlador

Recibe las solicitudes HTTP y coordina las operaciones
realizadas por los usuarios.

Archivo principal:

`ArbolController.java`

### Servicios

Contienen la lógica relacionada con la administración
de árboles y fotografías.

Archivos:

- `ArbolService.java`
- `FotoService.java`

### Repositorio

Proporciona las operaciones de persistencia mediante
Spring Data JPA y Hibernate.

Archivo:

`ArbolRepository.java`

---

## 6. Estructura del proyecto

```text
ArbolFideWeb/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── arbolfide/
│   │   │           ├── ArbolFideWebApplication.java
│   │   │           │
│   │   │           ├── modelo/
│   │   │           │   └── Arbol.java
│   │   │           │
│   │   │           ├── repositorio/
│   │   │           │   └── ArbolRepository.java
│   │   │           │
│   │   │           ├── servicio/
│   │   │           │   ├── ArbolService.java
│   │   │           │   └── FotoService.java
│   │   │           │
│   │   │           ├── controlador/
│   │   │           │   └── ArbolController.java
│   │   │           │
│   │   │           └── configuracion/
│   │   │               └── WebConfig.java
│   │   │
│   │   └── resources/
│   │       ├── application.properties
│   │       │
│   │       └── templates/
│   │           ├── listar.html
│   │           └── formulario.html
│   │
│   └── test/
│
├── uploads/
│
├── Evidencias/
│
├── Informe/
│
├── arbolfide_db.sql
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

---

## 7. Base de datos

La aplicación utiliza MySQL como sistema gestor de
bases de datos.

**Nombre de la base de datos:**

`arbolfide_db`

**Tabla principal:**

`arbol`

### Estructura de la tabla

| Campo | Tipo de dato | Descripción |
|---|---|---|
| id_arbol | BIGINT | Identificador único |
| nombre_comun | VARCHAR(100) | Nombre común |
| nombre_cientifico | VARCHAR(150) | Nombre científico |
| especie | VARCHAR(100) | Especie |
| altura | DECIMAL(6,2) | Altura |
| edad | INT | Edad |
| ubicacion | VARCHAR(150) | Ubicación |
| descripcion | TEXT | Descripción |
| ruta_foto | VARCHAR(255) | Ruta de fotografía |
| fecha_registro | TIMESTAMP | Fecha de registro |

El archivo `arbolfide_db.sql` contiene las instrucciones
necesarias para crear la base de datos y su tabla principal.

---

## 8. Requisitos para ejecutar el proyecto

Antes de ejecutar ArbolFideWeb es necesario contar con:

1. Java Development Kit (JDK) 21.
2. MySQL Server instalado y en funcionamiento.
3. Apache NetBeans o un entorno compatible con proyectos Maven.
4. Conexión a Internet para descargar dependencias, si todavía
   no se encuentran disponibles localmente.

El proyecto incluye Maven Wrapper, por lo que no es necesario
instalar Maven por separado para ejecutar los comandos indicados.

---

## 9. Instalación y configuración

### Paso 1. Obtener el proyecto

Extraer el archivo ZIP entregado.

Abrir la carpeta `ArbolFideWeb` desde Apache NetBeans.

### Paso 2. Crear la base de datos

Abrir MySQL Workbench.

Ejecutar el archivo:

`arbolfide_db.sql`

Este archivo permite crear la base de datos y la tabla
utilizadas por la aplicación.

### Paso 3. Configurar la conexión

Abrir el archivo:

`src/main/resources/application.properties`

Verificar que la configuración de conexión corresponda
con el servidor MySQL utilizado.

La aplicación utiliza una variable de entorno llamada:

`DB_PASSWORD`

Esta variable permite proporcionar la contraseña de MySQL
sin almacenarla directamente en el código fuente.

### Paso 4. Configurar la contraseña

Abrir PowerShell dentro de la carpeta principal del proyecto.

Ejecutar:

```powershell
$env:DB_PASSWORD = Read-Host "Introduce la contraseña de MySQL"
```

Introducir la contraseña correspondiente al usuario
configurado para la conexión con MySQL.

La variable estará disponible durante la sesión actual
de PowerShell.

### Paso 5. Ejecutar la aplicación

En la misma ventana de PowerShell, ejecutar:

```powershell
.\mvnw.cmd spring-boot:run
```

Esperar a que Spring Boot termine de iniciar.

### Paso 6. Acceder desde el navegador

Abrir un navegador web e ingresar:

http://localhost:8080/arboles

La aplicación mostrará el listado principal de árboles.

---

## 10. Compilación del proyecto

Para compilar el proyecto se puede ejecutar:

```powershell
.\mvnw.cmd package -DskipTests
```

Este comando permite compilar y empaquetar la aplicación
sin ejecutar las pruebas automatizadas.

Los archivos generados durante la compilación se
almacenan en la carpeta `target`.

---

## 11. Operaciones CRUD

La aplicación implementa las siguientes operaciones:

| Operación | Descripción |
|---|---|
| CREATE | Registrar nuevos árboles |
| READ | Consultar árboles existentes |
| UPDATE | Modificar información registrada |
| DELETE | Eliminar árboles |

Estas operaciones se implementan mediante Spring Data JPA
y Hibernate, utilizando MySQL como sistema de almacenamiento.

---

## 12. Persistencia de datos con Hibernate

Hibernate permite establecer una relación entre la entidad
Java `Arbol` y la tabla `arbol` de MySQL.

El proyecto utiliza anotaciones de Jakarta Persistence
para definir el mapeo objeto-relacional.

Entre las anotaciones utilizadas se encuentran:

- `@Entity`
- `@Table`
- `@Id`
- `@GeneratedValue`
- `@Column`

Spring Data JPA proporciona las operaciones necesarias
para administrar las entidades persistentes.

De esta manera, la aplicación puede almacenar, recuperar,
actualizar y eliminar registros mediante objetos Java.

---

## 13. Administración de fotografías

Las fotografías seleccionadas por los usuarios se almacenan
en la carpeta:

`uploads/`

El sistema utiliza identificadores UUID para generar
nombres únicos y reducir los conflictos entre archivos.

La base de datos almacena la ruta correspondiente a
cada fotografía mediante el campo `ruta_foto`.

La configuración `WebConfig.java` permite acceder
a las imágenes desde el navegador mediante la ruta:

`/uploads/**`

---

## 14. Pruebas realizadas

Durante el desarrollo se efectuaron pruebas funcionales
para verificar las características principales del sistema.

Las verificaciones incluyeron:

- Acceso a la aplicación web.
- Registro de nuevos árboles.
- Consulta de información.
- Persistencia en MySQL.
- Actualización de registros.
- Conservación de fotografías durante la edición.
- Eliminación de árboles.
- Verificación de eliminación en MySQL.
- Almacenamiento y visualización de fotografías.
- Compilación y ejecución mediante Maven.

Las evidencias correspondientes se encuentran
organizadas en la carpeta `Evidencias`.

---

## 15. Documentación del proyecto

El informe académico se encuentra disponible en
la carpeta:

`Informe/`

Esta carpeta contiene la documentación correspondiente
al desarrollo de ArbolFideWeb.

El informe incluye:

1. Introducción.
2. Objetivos.
3. Descripción general del proyecto.
4. Tecnologías utilizadas.
5. Desarrollo e implementación.
6. Funcionamiento del sistema.
7. Implementación de Hibernate.
8. Pruebas realizadas y evidencias.
9. Conclusiones y recomendaciones.
10. Referencias bibliográficas.
11. Anexos.

---

## 16. Consideraciones importantes

- La aplicación fue desarrollada con fines académicos.
- La ejecución se realiza mediante un servidor local.
- Es necesario contar con MySQL en funcionamiento.
- La contraseña de la base de datos debe proporcionarse
  mediante la variable de entorno correspondiente.
- Las fotografías se almacenan localmente.
- El proyecto no incorpora un sistema de autenticación
  de usuarios.
- No se recomienda desplegar la aplicación directamente
  en producción sin incorporar controles adicionales
  de seguridad y configuración.

---

## 17. Autor

**Luis Guillermo Rivero**

Universidad Fidélitas

Curso: Desarrollo de Aplicaciones Web y Patrones

Práctica #1: Desarrollo de programas web que utilizan Hibernate

Año: 2026

---

## 18. Estado del proyecto

**Estado:** Desarrollo académico finalizado.

El proyecto implementa las operaciones CRUD y la
persistencia de información mediante Hibernate,
Spring Data JPA y MySQL.

Las funcionalidades principales fueron verificadas
mediante pruebas manuales realizadas durante el desarrollo.