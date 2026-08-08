package com.pe.idat.saas_libros.saas_libros.modules.biblioteca_libro.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "ActualizarStockRequest", description = "Dato para actualizar el stock disponible de un libro.")
public record ActualizarStockRequest(
        @Schema(description = "Nuevo stock", example = "56")
        Integer stock
) {}
