package com.pe.idat.saas_libros.saas_libros.modules.usuario.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "EditarUsuarioRequest", description = "Datos para editar el usuario en sesión.")
public record EditarUsuarioRequest(
        @Schema(description = "Nuevo nombre de la biblioteca.", example = "NuevaBiblioteca 1")
        String nombreBiblioteca,

        @Schema(description = "Nuevo correo electrónico", example = "correo2@gmail.com")
        String email,

        @Schema(description = "Nueva contraseña", example = "fedcba654321")
        String contrasenia
) {}