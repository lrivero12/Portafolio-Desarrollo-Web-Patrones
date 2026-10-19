package com.arbolfide.repositorio;

/*
 * ==========================================================
 * UNIVERSIDAD FIDÉLITAS
 * Curso: Desarrollo de Aplicaciones Web y Patrones
 * Práctica #1: Desarrollo de programas web con Hibernate
 *
 * Estudiante: Luis Guillermo Rivero
 * Proyecto: ArbolFideWeb
 *
 * Descripción:
 * Esta interfaz representa el repositorio de datos
 * encargado de realizar las operaciones CRUD sobre
 * la tabla "arbol" de la base de datos MySQL.
 *
 * Utiliza Spring Data JPA e Hibernate para realizar
 * las operaciones de persistencia de información.
 * ==========================================================
 */

import com.arbolfide.modelo.Arbol;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/*
 * La anotación @Repository identifica esta interfaz
 * como un componente de acceso a datos.
 *
 * JpaRepository proporciona automáticamente métodos
 * para guardar, consultar, actualizar y eliminar registros.
 *
 * Arbol:
 * Representa la entidad que administrará el repositorio.
 *
 * Long:
 * Representa el tipo de dato de la clave primaria
 * de la entidad Arbol.
 */

@Repository
public interface ArbolRepository extends JpaRepository<Arbol, Long> {

    /*
     * No es necesario programar manualmente los métodos
     * CRUD básicos, porque JpaRepository ya los incluye.
     *
     * Algunos de los métodos disponibles son:
     *
     * save(arbol):
     * Guarda un árbol nuevo o actualiza uno existente.
     *
     * findAll():
     * Recupera todos los árboles registrados.
     *
     * findById(id):
     * Busca un árbol utilizando su identificador.
     *
     * deleteById(id):
     * Elimina un árbol mediante su identificador.
     *
     * existsById(id):
     * Verifica si existe un árbol con el ID indicado.
     *
     * count():
     * Devuelve la cantidad total de árboles registrados.
     */
}