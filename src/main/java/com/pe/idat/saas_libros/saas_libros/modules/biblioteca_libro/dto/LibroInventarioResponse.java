package com.pe.idat.saas_libros.saas_libros.modules.biblioteca_libro.dto;

import java.util.List;

public record LibroInventarioResponse(
        String titulo,
        String anio,
        List<String> generos,
        String autor,
        Double precio,
        Integer stock
) { }
