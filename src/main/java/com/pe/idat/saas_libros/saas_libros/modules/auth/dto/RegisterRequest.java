package com.pe.idat.saas_libros.saas_libros.modules.auth.dto;

public record RegisterRequest(
        String nombreUsuario,
        String telefonoUsuario,
        String dni,
        String nombreBiblioteca,
        String razonSocial,
        String telefonoBiblioteca,
        Long paisID,
        String departamento,
        String distrito,
        String referencias,
        String email,
        String contrasenia
) {}
