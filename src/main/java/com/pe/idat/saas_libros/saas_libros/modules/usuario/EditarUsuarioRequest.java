package com.pe.idat.saas_libros.saas_libros.modules.usuario;

public record EditarUsuarioRequest(
        String nombreBiblioteca,
        String email,
        String password,
        String telefono
) {}