package com.pe.idat.saas_libros.saas_libros.modules.autor.dto;

public record AutorResponse(
        Long id,
        String nombre,
        String apellido,
        String fechaNacimiento,
        String pais
) { }
