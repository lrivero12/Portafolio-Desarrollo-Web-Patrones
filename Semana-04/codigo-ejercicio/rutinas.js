function eliminarCategoria(idCategoria) {

    if (confirm("¿Desea eliminar esta categoría?")) {
        window.location.href =
            "/categoria/eliminar/" + idCategoria;
    }
}