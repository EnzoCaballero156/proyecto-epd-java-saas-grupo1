package com.pe.idat.saas_libros.saas_libros.modules.auth;

public record LoginRequest(
        String email,
        String password,
        String pais
) {}
