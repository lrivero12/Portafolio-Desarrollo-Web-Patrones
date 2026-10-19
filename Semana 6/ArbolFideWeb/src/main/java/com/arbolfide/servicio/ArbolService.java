package com.arbolfide.servicio;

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
 * Esta clase implementa la lógica de negocio necesaria
 * para administrar los árboles registrados en el sistema.
 *
 * Se utiliza Spring Data JPA e Hibernate para ejecutar
 * las operaciones CRUD sobre la base de datos MySQL.
 *
 * La clase funciona como intermediaria entre los
 * controladores web y el repositorio de datos.
 * ==========================================================
 */

import com.arbolfide.modelo.Arbol;
import com.arbolfide.repositorio.ArbolRepository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/*
 * @Service indica que esta clase contiene lógica
 * de negocio y debe ser administrada por Spring.
 *
 * Spring creará automáticamente una instancia de
 * esta clase para utilizarla en los controladores.
 */
@Service
public class ArbolService {

    /*
     * Repositorio encargado de acceder a la tabla
     * "arbol" mediante Spring Data JPA e Hibernate.
     */
    private final ArbolRepository arbolRepository;

    /*
     * Constructor utilizado para la inyección
     * de dependencias.
     *
     * Spring proporciona automáticamente una instancia
     * de ArbolRepository cuando crea este servicio.
     */
    public ArbolService(ArbolRepository arbolRepository) {
        this.arbolRepository = arbolRepository;
    }

    // ======================================================
    // 1. LISTAR TODOS LOS ÁRBOLES
    // ======================================================

    /*
     * Recupera todos los registros almacenados
     * en la tabla "arbol".
     *
     * El método findAll() es proporcionado
     * automáticamente por JpaRepository.
     *
     * @return Lista de árboles registrados.
     */
    @Transactional(readOnly = true)
    public List<Arbol> listarArboles() {

        return arbolRepository.findAll();

    }

    // ======================================================
    // 2. GUARDAR O ACTUALIZAR UN ÁRBOL
    // ======================================================

    /*
     * Guarda un árbol nuevo o actualiza uno existente.
     *
     * Si el objeto no tiene identificador, Hibernate
     * realizará una operación de inserción.
     *
     * Si el objeto representa un registro existente,
     * Hibernate podrá actualizar sus datos.
     *
     * @param arbol Objeto que contiene los datos.
     * @return Árbol guardado en la base de datos.
     */
    @Transactional
    public Arbol guardarArbol(Arbol arbol) {

        return arbolRepository.save(arbol);

    }

    // ======================================================
    // 3. BUSCAR UN ÁRBOL POR SU IDENTIFICADOR
    // ======================================================

    /*
     * Busca un árbol utilizando su clave primaria.
     *
     * Optional permite representar el resultado
     * de una búsqueda que puede encontrar o no
     * un registro.
     *
     * @param id Identificador del árbol.
     * @return Optional con el árbol encontrado.
     */
    @Transactional(readOnly = true)
    public Optional<Arbol> buscarArbolPorId(Long id) {

        return arbolRepository.findById(id);

    }

    // ======================================================
    // 4. ELIMINAR UN ÁRBOL
    // ======================================================

    /*
     * Elimina un árbol utilizando su identificador.
     *
     * Primero se comprueba si existe el registro
     * para evitar intentar eliminar un árbol
     * que no está almacenado en la base de datos.
     *
     * @param id Identificador del árbol.
     * @return true si se eliminó; false si no existía.
     */
    @Transactional
    public boolean eliminarArbol(Long id) {

        if (arbolRepository.existsById(id)) {

            arbolRepository.deleteById(id);

            return true;

        }

        return false;

    }

    // ======================================================
    // 5. VERIFICAR SI EXISTE UN ÁRBOL
    // ======================================================

    /*
     * Comprueba si existe un árbol registrado
     * con el identificador proporcionado.
     *
     * Este método será útil para validar
     * operaciones de edición y eliminación.
     *
     * @param id Identificador del árbol.
     * @return true si existe; false en caso contrario.
     */
    @Transactional(readOnly = true)
    public boolean existeArbol(Long id) {

        return arbolRepository.existsById(id);

    }

    // ======================================================
    // 6. CONTAR LOS ÁRBOLES REGISTRADOS
    // ======================================================

    /*
     * Consulta la cantidad total de árboles
     * almacenados en la base de datos.
     *
     * Este método podrá utilizarse posteriormente
     * para mostrar estadísticas en la página web.
     *
     * @return Cantidad de árboles registrados.
     */
    @Transactional(readOnly = true)
    public long contarArboles() {

        return arbolRepository.count();

    }

}