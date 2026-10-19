package com.arbolfide.configuracion;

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
 * Clase de configuración de Spring MVC.
 *
 * Permite que las fotografías almacenadas en la carpeta
 * uploads puedan visualizarse desde el navegador.
 *
 * ==========================================================
 */

import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    // =====================================================
    // CONFIGURACIÓN DE RECURSOS ESTÁTICOS
    // =====================================================

    /*
     * Este método permite que Spring Boot encuentre
     * las fotografías almacenadas en la carpeta uploads.
     *
     * Ejemplo:
     *
     * Ruta física:
     * ArbolFideWeb/uploads/fotografia.jpg
     *
     * Ruta pública:
     * /uploads/fotografia.jpg
     */

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        // Obtener la ubicación física de la carpeta uploads.
        Path carpetaFotos = Paths.get("uploads")
                .toAbsolutePath()
                .normalize();

        /*
         * Convertir la ruta física a una dirección URI.
         *
         * Esto permite utilizar correctamente las rutas
         * de archivos en Windows.
         */
        String ubicacionFotos = carpetaFotos.toUri().toString();

        // Registrar la ruta pública para las fotografías.
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations(ubicacionFotos);
    }
}