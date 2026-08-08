package com.pe.idat.saas_libros.saas_libros.modules.auth.dto;

public record LoginRequest(
        String email,
        String contrasenia,
        String pais
) {}
