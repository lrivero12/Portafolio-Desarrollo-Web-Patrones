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
 * Servicio encargado de gestionar las fotografías
 * asociadas con los árboles registrados.
 *
 * Funcionalidades:
 * 1. Validar el formato de las fotografías.
 * 2. Verificar el tamaño de los archivos.
 * 3. Generar nombres únicos para las imágenes.
 * 4. Almacenar fotografías en la carpeta uploads.
 * 5. Devolver la ruta de la fotografía almacenada.
 * 6. Eliminar fotografías cuando sea necesario.
 * ==========================================================
 */

import java.io.IOException;
import java.io.InputStream;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FotoService {

    // =====================================================
    // 1. CONFIGURACIÓN DE LA CARPETA DE FOTOGRAFÍAS
    // =====================================================

    /*
     * Las fotografías se almacenarán en una carpeta
     * llamada uploads, ubicada en el directorio
     * desde el cual se ejecuta la aplicación.
     *
     * No utilizamos src/main/resources/static porque
     * esa carpeta forma parte de los recursos empaquetados
     * de la aplicación.
     */
    private final Path carpetaFotos =
            Paths.get("uploads")
                    .toAbsolutePath()
                    .normalize();

    // =====================================================
    // 2. GUARDAR UNA FOTOGRAFÍA
    // =====================================================

    /*
     * Este método recibe una fotografía desde el
     * formulario HTML.
     *
     * Comprueba:
     * - Que exista un archivo seleccionado.
     * - Que no supere los 10 MB.
     * - Que sea JPG, PNG o WEBP.
     * - Que su contenido tenga una firma válida.
     *
     * Si la fotografía es válida, la almacena
     * y devuelve su ruta pública.
     */
    public String guardarFoto(MultipartFile archivo)
            throws IOException {

        // =============================================
        // 2.1. COMPROBAR SI SE SELECCIONÓ UN ARCHIVO
        // =============================================

        if (archivo == null || archivo.isEmpty()) {
            return null;
        }

        // =============================================
        // 2.2. VALIDAR EL TAMAÑO DEL ARCHIVO
        // =============================================

        long tamanioMaximo = 10L * 1024 * 1024;

        if (archivo.getSize() > tamanioMaximo) {

            throw new IOException(
                    "La fotografía no puede superar los 10 MB."
            );
        }

        // =============================================
        // 2.3. VALIDAR EL TIPO DE FOTOGRAFÍA
        // =============================================

        String tipoContenido = archivo.getContentType();

        String extension;

        if ("image/jpeg".equals(tipoContenido)) {

            extension = ".jpg";

        } else if ("image/png".equals(tipoContenido)) {

            extension = ".png";

        } else if ("image/webp".equals(tipoContenido)) {

            extension = ".webp";

        } else {

            throw new IOException(
                    "Formato no permitido. "
                    + "Utiliza fotografías JPG, PNG o WEBP."
            );
        }

        // =============================================
        // 2.4. COMPROBAR LA FIRMA DEL ARCHIVO
        // =============================================

        /*
         * No basta con comprobar la extensión o el
         * tipo declarado por el navegador.
         *
         * También revisamos los primeros bytes para
         * comprobar que correspondan a una imagen.
         */
        byte[] cabecera;

        try (InputStream entrada = archivo.getInputStream()) {

            cabecera = entrada.readNBytes(12);
        }

        boolean firmaValida = false;

        // ---------------------------------------------
        // Validación de archivos JPG
        // ---------------------------------------------

        if ("image/jpeg".equals(tipoContenido)) {

            firmaValida = cabecera.length >= 3
                    && (cabecera[0] & 0xFF) == 0xFF
                    && (cabecera[1] & 0xFF) == 0xD8
                    && (cabecera[2] & 0xFF) == 0xFF;
        }

        // ---------------------------------------------
        // Validación de archivos PNG
        // ---------------------------------------------

        else if ("image/png".equals(tipoContenido)) {

            int[] firmaPNG = {
                137, 80, 78, 71, 13, 10, 26, 10
            };

            if (cabecera.length >= firmaPNG.length) {

                firmaValida = true;

                for (int i = 0; i < firmaPNG.length; i++) {

                    if ((cabecera[i] & 0xFF) != firmaPNG[i]) {

                        firmaValida = false;
                        break;
                    }
                }
            }
        }

        // ---------------------------------------------
        // Validación de archivos WEBP
        // ---------------------------------------------

        else if ("image/webp".equals(tipoContenido)) {

            firmaValida = cabecera.length >= 12
                    && cabecera[0] == 'R'
                    && cabecera[1] == 'I'
                    && cabecera[2] == 'F'
                    && cabecera[3] == 'F'
                    && cabecera[8] == 'W'
                    && cabecera[9] == 'E'
                    && cabecera[10] == 'B'
                    && cabecera[11] == 'P';
        }

        // Rechazar archivos que no sean imágenes válidas.

        if (!firmaValida) {

            throw new IOException(
                    "El archivo seleccionado "
                    + "no corresponde a una imagen válida."
            );
        }

        // =============================================
        // 2.5. CREAR LA CARPETA UPLOADS
        // =============================================

        /*
         * Si la carpeta todavía no existe,
         * Java la creará automáticamente.
         */
        Files.createDirectories(carpetaFotos);

        // =============================================
        // 2.6. GENERAR UN NOMBRE ÚNICO
        // =============================================

        /*
         * UUID genera un identificador único.
         *
         * Esto evita que dos fotografías con el mismo
         * nombre se sobrescriban accidentalmente.
         */
        String nombreArchivo =
                UUID.randomUUID().toString() + extension;

        // Construir la ruta completa del archivo.

        Path destino = carpetaFotos
                .resolve(nombreArchivo)
                .normalize();

        // =============================================
        // 2.7. GUARDAR LA FOTOGRAFÍA
        // =============================================

        /*
         * Se copia el archivo recibido desde el
         * formulario hacia la carpeta uploads.
         */
        try (InputStream entrada = archivo.getInputStream()) {

            Files.copy(
                    entrada,
                    destino,
                    StandardCopyOption.REPLACE_EXISTING
            );
        }

        // =============================================
        // 2.8. DEVOLVER LA RUTA DE LA FOTOGRAFÍA
        // =============================================

        /*
         * Esta ruta se almacenará en el atributo
         * rutaFoto de la entidad Arbol.
         *
         * Posteriormente Hibernate guardará esa
         * información en la base de datos MySQL.
         */
        return "/uploads/" + nombreArchivo;
    }

    // =====================================================
    // 3. ELIMINAR UNA FOTOGRAFÍA
    // =====================================================

    /*
     * Este método recibe la ruta de una fotografía
     * almacenada anteriormente.
     *
     * Se utiliza cuando:
     * - El usuario elimina un árbol.
     * - El usuario reemplaza una fotografía.
     */
    public void eliminarFoto(String rutaFoto)
            throws IOException {

        // =============================================
        // 3.1. VALIDAR LA RUTA RECIBIDA
        // =============================================

        if (rutaFoto == null || rutaFoto.isBlank()) {
            return;
        }

        /*
         * Únicamente se aceptan rutas que comiencen
         * con /uploads/.
         */
        String prefijo = "/uploads/";

        if (!rutaFoto.startsWith(prefijo)) {
            return;
        }

        // =============================================
        // 3.2. OBTENER EL NOMBRE DEL ARCHIVO
        // =============================================

        String nombreArchivo =
                rutaFoto.substring(prefijo.length());

        if (nombreArchivo.isBlank()) {
            return;
        }

        // =============================================
        // 3.3. CONSTRUIR LA RUTA FÍSICA
        // =============================================

        Path archivo = carpetaFotos
                .resolve(nombreArchivo)
                .normalize();

        // =============================================
        // 3.4. VALIDAR QUE EL ARCHIVO ESTÉ EN UPLOADS
        // =============================================

        /*
         * Evita que una ruta manipulada permita
         * eliminar archivos ubicados fuera de uploads.
         */
        if (!archivo.getParent().equals(carpetaFotos)) {

            throw new IOException(
                    "La ruta de la fotografía no es válida."
            );
        }

        // =============================================
        // 3.5. ELIMINAR EL ARCHIVO
        // =============================================

        /*
         * deleteIfExists evita generar un error
         * cuando el archivo ya no existe.
         */
        Files.deleteIfExists(archivo);
    }
}