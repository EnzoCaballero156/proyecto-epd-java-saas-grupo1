package com.pe.idat.saas_libros.saas_libros.modules.biblioteca_libro.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@Schema(name = "RegistrarLibroRequest", description = "Datos para registrar un libro al inventario de la biblioteca.")
public record RegistrarLibroRequest(
        @Schema(description = "ID del autor", example = "7")
        Long autorID,

        @Schema(description = "Título del libro", example = "Don Quijote de la Mancha")
        String titulo,

        @Schema(description = "Géneros del libro (por ID)", example = "[3, 6]")
        List<Long> generos,

        @Schema(description = "Año de publicación del libro", example = "1605")
        String anio,

        @Schema(description = "Precio del libro", example = "70.50")
        Double precio,

        @Schema(description = "Stock disponible", example = "120")
        Integer stock
) {}
