# Semana 5 - Generalización de Operaciones para Otras Tablas

## Resumen de la semana

Durante la Semana 5 se estudió la generalización de las operaciones CRUD para
otras tablas de una aplicación web desarrollada con Spring. Como ejemplo
principal se trabajó con la entidad Producto, aplicando una estructura similar
a la utilizada anteriormente para Categoría.

## CRUD de Productos

Para implementar la gestión de productos se trabajó con las diferentes capas
de la aplicación:

- Domain: definición de la entidad Producto.
- Repository: acceso y persistencia de los datos.
- Service: implementación de la lógica relacionada con productos.
- Controller: gestión de las solicitudes y comunicación con las vistas.

La implementación permitió reutilizar la estructura desarrollada previamente
para otras entidades y adaptarla a los requerimientos específicos de Producto.

## Templates y Fragmentos

También se desarrollaron las vistas necesarias para el CRUD de productos
mediante templates y fragmentos reutilizables.

Se tomó como referencia la estructura utilizada para Categoría y se creó una
nueva carpeta para Producto, realizando las modificaciones necesarias en los
archivos HTML y en el controlador.

Esto permitió implementar interfaces para:

- Listar productos.
- Agregar productos.
- Modificar productos.
- Eliminar productos.

## Base de Datos en la Nube con Aiven

Durante la semana también se trabajó con Aiven para alojar una base de datos
MySQL en la nube.

Se realizó el proceso de creación del servicio, configuración de la conexión
desde MySQL Workbench y ejecución del script de creación de tablas.

Posteriormente se modificó la configuración de la aplicación para utilizar la
base de datos alojada en Aiven y se realizaron pruebas de las operaciones CRUD.

## Proyecto - Fidness Web

Como parte de la Semana 5 también se desarrolló el primer avance del proyecto
Fidness Web, un sistema web orientado a la gestión integral de un gimnasio.

Para este avance se realizaron:

- 15 historias de usuario.
- Criterios de aceptación.
- Definición de los roles Cliente, Entrenador y Administrador.
- Diseño del prototipo en Figma.
- Design System.
- Interfaces de acceso, cliente, entrenador y administrador.
- Diseño de las funcionalidades de rutinas, ejercicios, membresías y reservas.

Este avance permite establecer los requerimientos y la estructura visual que
servirán como base para las siguientes etapas de implementación del proyecto.

## Aprendizajes

Esta semana permitió comprender cómo reutilizar y adaptar una estructura CRUD
para diferentes entidades de una aplicación, manteniendo una separación entre
las capas Domain, Repository, Service y Controller. También permitió aplicar
templates y fragmentos reutilizables y conectar la aplicación con una base de
datos MySQL alojada en la nube mediante Aiven.

Además, mediante el avance de Fidness Web se reforzó la importancia de definir
las historias de usuario y diseñar un prototipo antes de comenzar la
implementación de las funcionalidades.