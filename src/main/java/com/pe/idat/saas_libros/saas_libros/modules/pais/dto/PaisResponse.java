package com.pe.idat.saas_libros.saas_libros.modules.pais.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public record PaisResponse(
        Long id,
        String nombre
) { }
