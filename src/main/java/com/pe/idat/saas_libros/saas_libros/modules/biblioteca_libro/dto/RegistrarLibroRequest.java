package com.pe.idat.saas_libros.saas_libros.modules.biblioteca_libro.dto;

import java.util.List;

public record RegistrarLibroRequest(
        Long autorID,
        String titulo,
        List<Long> generos,
        String anio,
        Double precio,
        Integer stock
) {}
