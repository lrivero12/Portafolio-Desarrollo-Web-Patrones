package com.arbolfide.controlador;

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
 * Controlador MVC encargado de gestionar las operaciones
 * CRUD de árboles y sus fotografías.
 *
 * Recibe las solicitudes HTTP, utiliza los servicios
 * correspondientes y devuelve las vistas Thymeleaf.
 * ==========================================================
 */

import com.arbolfide.modelo.Arbol;
import com.arbolfide.servicio.ArbolService;
import com.arbolfide.servicio.FotoService;

import jakarta.validation.Valid;

import java.io.IOException;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/arboles")
public class ArbolController {

    // Servicio encargado de las operaciones CRUD.
    private final ArbolService arbolService;

    // Servicio encargado de gestionar las fotografías.
    private final FotoService fotoService;

    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    /*
     * Spring Boot inyecta automáticamente los servicios
     * necesarios para ejecutar las operaciones.
     */
    public ArbolController(
            ArbolService arbolService,
            FotoService fotoService) {

        this.arbolService = arbolService;
        this.fotoService = fotoService;
    }

    // =====================================================
    // 1. CONSULTAR ÁRBOLES
    // =====================================================

    /*
     * Obtiene todos los árboles almacenados en MySQL
     * y envía los resultados a listar.html.
     */
    @GetMapping
    public String listarArboles(Model model) {

        model.addAttribute(
                "arboles",
                arbolService.listarArboles()
        );

        model.addAttribute(
                "totalArboles",
                arbolService.contarArboles()
        );

        return "listar";
    }

    // =====================================================
    // 2. MOSTRAR FORMULARIO DE REGISTRO
    // =====================================================

    /*
     * Crea un objeto Arbol vacío para permitir
     * registrar un nuevo árbol.
     */
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {

        model.addAttribute("arbol", new Arbol());

        model.addAttribute(
                "titulo",
                "Registrar nuevo árbol"
        );

        return "formulario";
    }

    // =====================================================
    // 3. REGISTRAR O ACTUALIZAR UN ÁRBOL
    // =====================================================

    /*
     * Recibe los datos del formulario y la fotografía.
     *
     * @Valid comprueba las restricciones de la entidad.
     * BindingResult contiene los errores de validación.
     * MultipartFile representa el archivo seleccionado.
     */
    @PostMapping("/guardar")
    public String guardarArbol(
            @Valid @ModelAttribute("arbol") Arbol arbol,
            BindingResult resultado,
            @RequestParam(value = "foto", required = false)
            MultipartFile foto,
            Model model,
            RedirectAttributes redirectAttributes) {

        // =============================================
        // 3.1. VALIDAR LOS DATOS DEL FORMULARIO
        // =============================================

        if (resultado.hasErrors()) {

            model.addAttribute(
                    "titulo",
                    arbol.getIdArbol() == null
                            ? "Registrar nuevo árbol"
                            : "Editar árbol"
            );

            /*
             * Si se está editando, recuperar la fotografía
             * existente para conservarla en el formulario.
             */
            if (arbol.getIdArbol() != null) {

                arbolService.buscarArbolPorId(arbol.getIdArbol())
                        .ifPresent(existente ->
                                arbol.setRutaFoto(
                                        existente.getRutaFoto()
                                )
                        );
            }

            return "formulario";
        }

        // =============================================
        // 3.2. IDENTIFICAR REGISTRO O ACTUALIZACIÓN
        // =============================================

        Arbol arbolExistente = null;

        if (arbol.getIdArbol() != null) {

            Optional<Arbol> resultadoBusqueda =
                    arbolService.buscarArbolPorId(
                            arbol.getIdArbol()
                    );

            if (resultadoBusqueda.isEmpty()) {

                redirectAttributes.addFlashAttribute(
                        "error",
                        "El árbol que intentas modificar no existe."
                );

                return "redirect:/arboles";
            }

            arbolExistente = resultadoBusqueda.get();

            /*
             * Conservar la fotografía anterior
             * cuando no se selecciona una nueva.
             */
            arbol.setRutaFoto(
                    arbolExistente.getRutaFoto()
            );
        }

        // =============================================
        // 3.3. PREPARAR RUTAS DE FOTOGRAFÍAS
        // =============================================

        String fotoAnterior = arbolExistente != null
                ? arbolExistente.getRutaFoto()
                : null;

        String fotoNueva = null;

        try {

            // =========================================
            // 3.4. GUARDAR FOTOGRAFÍA NUEVA
            // =========================================

            if (foto != null && !foto.isEmpty()) {

                /*
                 * FotoService valida el archivo,
                 * genera un nombre único y lo almacena
                 * en la carpeta uploads.
                 */
                fotoNueva = fotoService.guardarFoto(foto);

                /*
                 * La ruta pública se asigna a la entidad
                 * para que Hibernate la guarde en MySQL.
                 */
                arbol.setRutaFoto(fotoNueva);
            }

            // =========================================
            // 3.5. GUARDAR EL ÁRBOL EN MYSQL
            // =========================================

            arbolService.guardarArbol(arbol);

            // =========================================
            // 3.6. ELIMINAR FOTOGRAFÍA REEMPLAZADA
            // =========================================

            /*
             * La fotografía anterior se elimina
             * únicamente después de guardar
             * correctamente la actualización.
             */
            if (fotoNueva != null
                    && fotoAnterior != null
                    && !fotoAnterior.isBlank()) {

                try {

                    fotoService.eliminarFoto(fotoAnterior);

                } catch (IOException ex) {

                    System.err.println(
                            "No se pudo eliminar la fotografía anterior: "
                            + ex.getMessage()
                    );
                }
            }

            // =========================================
            // 3.7. MOSTRAR MENSAJE DE CONFIRMACIÓN
            // =========================================

            String mensaje = arbolExistente == null
                    ? "El árbol se registró correctamente."
                    : "El árbol se actualizó correctamente.";

            redirectAttributes.addFlashAttribute(
                    "mensaje",
                    mensaje
            );

            return "redirect:/arboles";

        } catch (IOException ex) {

            // =========================================
            // 3.8. MANEJAR ERRORES DE FOTOGRAFÍA
            // =========================================

            model.addAttribute(
                    "errorFoto",
                    ex.getMessage()
            );

            model.addAttribute(
                    "titulo",
                    arbol.getIdArbol() == null
                            ? "Registrar nuevo árbol"
                            : "Editar árbol"
            );

            /*
             * Restaurar la fotografía anterior
             * si ocurrió un error durante la carga.
             */
            if (arbolExistente != null) {

                arbol.setRutaFoto(
                        arbolExistente.getRutaFoto()
                );
            }

            return "formulario";

        } catch (RuntimeException ex) {

            // =========================================
            // 3.9. LIMPIAR ARCHIVOS SI FALLA MYSQL
            // =========================================

            /*
             * Si se guardó una fotografía nueva, pero
             * falló la operación de base de datos,
             * intentar eliminar el archivo recién creado.
             */
            if (fotoNueva != null) {

                try {

                    fotoService.eliminarFoto(fotoNueva);

                } catch (IOException errorArchivo) {

                    System.err.println(
                            "No se pudo eliminar la fotografía nueva: "
                            + errorArchivo.getMessage()
                    );
                }
            }

            throw ex;
        }
    }

    // =====================================================
    // 4. EDITAR UN ÁRBOL
    // =====================================================

    /*
     * Busca el árbol seleccionado por su identificador
     * y muestra sus datos en formulario.html.
     */
    @GetMapping("/editar/{id}")
    public String editarArbol(
            @PathVariable Long id,
            Model model,
            RedirectAttributes redirectAttributes) {

        Optional<Arbol> resultadoBusqueda =
                arbolService.buscarArbolPorId(id);

        if (resultadoBusqueda.isEmpty()) {

            redirectAttributes.addFlashAttribute(
                    "error",
                    "No se encontró el árbol solicitado."
            );

            return "redirect:/arboles";
        }

        Arbol arbol = resultadoBusqueda.get();

        model.addAttribute("arbol", arbol);

        model.addAttribute(
                "titulo",
                "Editar árbol"
        );

        return "formulario";
    }

    // =====================================================
    // 5. ELIMINAR UN ÁRBOL
    // =====================================================

    /*
     * Elimina un árbol de MySQL y posteriormente
     * elimina su fotografía asociada.
     */
    @PostMapping("/eliminar/{id}")
    public String eliminarArbol(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        Optional<Arbol> resultadoBusqueda =
                arbolService.buscarArbolPorId(id);

        if (resultadoBusqueda.isEmpty()) {

            redirectAttributes.addFlashAttribute(
                    "error",
                    "No se encontró el árbol que intentas eliminar."
            );

            return "redirect:/arboles";
        }

        Arbol arbol = resultadoBusqueda.get();

        String rutaFoto = arbol.getRutaFoto();

        // =============================================
        // 5.1. ELIMINAR REGISTRO DE MYSQL
        // =============================================

        boolean eliminado =
                arbolService.eliminarArbol(id);

        if (!eliminado) {

            redirectAttributes.addFlashAttribute(
                    "error",
                    "No fue posible eliminar el árbol."
            );

            return "redirect:/arboles";
        }

        // =============================================
        // 5.2. ELIMINAR FOTOGRAFÍA ASOCIADA
        // =============================================

        if (rutaFoto != null && !rutaFoto.isBlank()) {

            try {

                fotoService.eliminarFoto(rutaFoto);

            } catch (IOException ex) {

                System.err.println(
                        "No se pudo eliminar la fotografía: "
                        + ex.getMessage()
                );
            }
        }

        // =============================================
        // 5.3. MOSTRAR CONFIRMACIÓN
        // =============================================

        redirectAttributes.addFlashAttribute(
                "mensaje",
                "El árbol se eliminó correctamente."
        );

        return "redirect:/arboles";
    }
}