package com.pe.idat.saas_libros.saas_libros.modules.usuario.dto;

public record EditarUsuarioRequest(
        String nombreBiblioteca,
        String email,
        String contrasenia,
        String telefono
) {}