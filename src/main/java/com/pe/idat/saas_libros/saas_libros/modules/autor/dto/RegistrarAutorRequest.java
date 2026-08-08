package com.pe.idat.saas_libros.saas_libros.modules.autor.dto;

public record RegistrarAutorRequest(
        Long paisID,
        String nombre,
        String apellido,
        String fechaNacimiento
) {}
