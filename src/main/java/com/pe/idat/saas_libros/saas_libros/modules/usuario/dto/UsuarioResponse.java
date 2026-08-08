package com.pe.idat.saas_libros.saas_libros.modules.usuario.dto;

public record UsuarioResponse(
        String nombreUsuario,
        String nombreBiblioteca,
        String razonSocial,
        String pais,
        String email
) { }
