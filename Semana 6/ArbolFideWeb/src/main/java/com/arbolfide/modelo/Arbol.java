package com.arbolfide.modelo;

/*
 * Universidad Fidélitas
 * Curso: Desarrollo de Aplicaciones Web y Patrones
 * Práctica #1: Desarrollo de programas web que utilizan Hibernate
 *
 * Estudiante: Luis Guillermo Rivero
 * Proyecto: ArbolFideWeb
 *
 * Descripción:
 * Esta clase representa el modelo de datos de un árbol.
 *
 * Se utiliza JPA con Hibernate para relacionar los atributos
 * de Java con las columnas de la tabla "arbol" en MySQL.
 */

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/*
 * @Entity indica que esta clase es una entidad administrada
 * por JPA e Hibernate.
 *
 * @Table especifica el nombre de la tabla correspondiente
 * en la base de datos.
 */
@Entity
@Table(name = "arbol")
public class Arbol {

    /*
     * Identificador único del árbol.
     *
     * @Id establece la clave primaria.
     * @GeneratedValue indica que MySQL genera el ID
     * automáticamente mediante AUTO_INCREMENT.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_arbol")
    private Long idArbol;

    /*
     * Nombre común del árbol.
     *
     * @NotBlank impide registrar valores vacíos.
     * @Size limita la cantidad de caracteres.
     */
    @NotBlank(message = "El nombre común es obligatorio")
    @Size(max = 100, message = "Máximo 100 caracteres")
    @Column(name = "nombre_comun", nullable = false, length = 100)
    private String nombreComun;

    /*
     * Nombre científico del árbol.
     */
    @NotBlank(message = "El nombre científico es obligatorio")
    @Size(max = 150, message = "Máximo 150 caracteres")
    @Column(name = "nombre_cientifico", nullable = false, length = 150)
    private String nombreCientifico;

    /*
     * Especie o clasificación del árbol.
     */
    @NotBlank(message = "La especie es obligatoria")
    @Size(max = 100, message = "Máximo 100 caracteres")
    @Column(name = "especie", nullable = false, length = 100)
    private String especie;

    /*
     * Altura aproximada del árbol en metros.
     *
     * BigDecimal permite representar valores decimales
     * con precisión, evitando errores de redondeo.
     */
    @NotNull(message = "La altura es obligatoria")
    @DecimalMin(value = "0.01", message = "La altura debe ser mayor que cero")
    @Column(name = "altura", nullable = false, precision = 6, scale = 2)
    private BigDecimal altura;

    /*
     * Edad aproximada del árbol en años.
     */
    @NotNull(message = "La edad es obligatoria")
    @Min(value = 0, message = "La edad no puede ser negativa")
    @Column(name = "edad", nullable = false)
    private Integer edad;

    /*
     * Ubicación donde se encuentra el árbol.
     */
    @NotBlank(message = "La ubicación es obligatoria")
    @Size(max = 150, message = "Máximo 150 caracteres")
    @Column(name = "ubicacion", nullable = false, length = 150)
    private String ubicacion;

    /*
     * Descripción adicional del árbol.
     *
     * Este atributo es opcional.
     */
    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    /*
     * Ruta o nombre del archivo de fotografía.
     *
     * Se almacenará una referencia a la imagen,
     * no el archivo binario dentro de MySQL.
     */
    @Column(name = "ruta_foto", length = 255)
    private String rutaFoto;

    /*
     * Fecha y hora en que se registró el árbol.
     *
     * El valor inicial se genera automáticamente
     * cuando se crea un objeto nuevo.
     */
    @Column(name = "fecha_registro", insertable = false, updatable = false)
    private LocalDateTime fechaRegistro;

    /*
     * Constructor vacío.
     *
     * JPA necesita un constructor sin parámetros
     * para crear las entidades.
     */
    public Arbol() {
    }

    // =====================================================
    // MÉTODOS GETTERS Y SETTERS
    // =====================================================

    /*
     * Los getters permiten consultar los atributos.
     * Los setters permiten modificar sus valores.
     *
     * Estos métodos serán utilizados por Hibernate,
     * los controladores y los formularios web.
     */

    public Long getIdArbol() {
        return idArbol;
    }

    public void setIdArbol(Long idArbol) {
        this.idArbol = idArbol;
    }

    public String getNombreComun() {
        return nombreComun;
    }

    public void setNombreComun(String nombreComun) {
        this.nombreComun = nombreComun;
    }

    public String getNombreCientifico() {
        return nombreCientifico;
    }

    public void setNombreCientifico(String nombreCientifico) {
        this.nombreCientifico = nombreCientifico;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public BigDecimal getAltura() {
        return altura;
    }

    public void setAltura(BigDecimal altura) {
        this.altura = altura;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getRutaFoto() {
        return rutaFoto;
    }

    public void setRutaFoto(String rutaFoto) {
        this.rutaFoto = rutaFoto;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}