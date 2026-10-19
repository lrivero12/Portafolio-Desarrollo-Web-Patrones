-- ==========================================================
-- UNIVERSIDAD FIDÉLITAS
-- Curso: Desarrollo de Aplicaciones Web y Patrones
-- Práctica #1: Desarrollo de programas web con Hibernate
--
-- Estudiante: Luis Guillermo Rivero
-- Proyecto: ArbolFideWeb
--
-- Descripción:
-- Script de creación de la base de datos utilizada
-- por el sistema web de gestión de árboles.
--
-- Tecnologías:
-- MySQL, Spring Boot, Hibernate y Thymeleaf.
-- ==========================================================


-- ==========================================================
-- 1. CREACIÓN DE LA BASE DE DATOS
-- ==========================================================

-- Crear la base de datos únicamente si no existe.

CREATE DATABASE IF NOT EXISTS arbolfide_db
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;


-- ==========================================================
-- 2. SELECCIÓN DE LA BASE DE DATOS
-- ==========================================================

USE arbolfide_db;


-- ==========================================================
-- 3. CREACIÓN DE LA TABLA ARBOL
-- ==========================================================

-- La tabla almacena la información general de cada árbol.
--
-- El identificador id_arbol funciona como llave primaria
-- y se genera automáticamente mediante AUTO_INCREMENT.

CREATE TABLE IF NOT EXISTS arbol (

    -- Identificador único del árbol.
    id_arbol BIGINT NOT NULL AUTO_INCREMENT,

    -- Nombre común utilizado para identificar el árbol.
    nombre_comun VARCHAR(100) NOT NULL,

    -- Nombre científico correspondiente a la especie.
    nombre_cientifico VARCHAR(150) NOT NULL,

    -- Especie a la que pertenece el árbol.
    especie VARCHAR(100) NOT NULL,

    -- Altura aproximada del árbol en metros.
    altura DECIMAL(6,2) NOT NULL,

    -- Edad estimada del árbol en años.
    edad INT NOT NULL,

    -- Ubicación geográfica del árbol.
    ubicacion VARCHAR(150) NOT NULL,

    -- Descripción y características adicionales.
    descripcion TEXT,

    -- Ruta donde se encuentra almacenada la fotografía.
    ruta_foto VARCHAR(255),

    -- Fecha y hora de registro.
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    -- Definición de la llave primaria.
    PRIMARY KEY (id_arbol)

) ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_unicode_ci;


-- ==========================================================
-- 4. VERIFICACIÓN DE LA ESTRUCTURA
-- ==========================================================

-- Mostrar las tablas existentes.

SHOW TABLES;


-- Mostrar los atributos y tipos de datos.

DESCRIBE arbol;


-- ==========================================================
-- 5. CONSULTA GENERAL DE ÁRBOLES
-- ==========================================================

-- Consultar todos los árboles registrados.

SELECT *
FROM arbol;


-- ==========================================================
-- 6. CONSULTA DE INFORMACIÓN PRINCIPAL
-- ==========================================================

-- Mostrar los datos principales de cada árbol.

SELECT
    id_arbol,
    nombre_comun,
    nombre_cientifico,
    especie,
    altura,
    edad,
    ubicacion
FROM arbol
ORDER BY id_arbol ASC;


-- ==========================================================
-- 7. CONSULTA DE FOTOGRAFÍAS
-- ==========================================================

-- Mostrar los árboles y las rutas de sus fotografías.

SELECT
    id_arbol,
    nombre_comun,
    ruta_foto
FROM arbol;


-- ==========================================================
-- 8. CONSULTA DEL TOTAL DE ÁRBOLES
-- ==========================================================

-- Contar los registros almacenados.

SELECT
    COUNT(*) AS total_arboles
FROM arbol;


-- ==========================================================
-- FIN DEL SCRIPT
-- Proyecto: ArbolFideWeb
-- Estudiante: Luis Guillermo Rivero
-- ==========================================================



SELECT
    id_arbol,
    nombre_comun,
    nombre_cientifico,
    especie,
    altura,
    edad,
    ubicacion,
    ruta_foto
FROM arbol;




