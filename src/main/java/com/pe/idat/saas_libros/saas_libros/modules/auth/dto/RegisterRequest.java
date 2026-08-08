package com.pe.idat.saas_libros.saas_libros.modules.auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(name = "RegisterRequest", description = "Datos para registrarse en el sistema.")
public record RegisterRequest(
        @Schema(description = "Nombre del usuario", example = "Adrián Pérez")
        @NotBlank
        String nombreUsuario,

        @Schema(description = "Teléfono del usuario", example = "912345678")
        @NotBlank
        String telefonoUsuario,

        @Schema(description = "Documento de identificación (DNI)", example = "01234567")
        @NotBlank
        String dni,

        @Schema(description = "Nombre de la biblioteca", example = "Biblioteca 1")
        @NotBlank
        String nombreBiblioteca,

        @Schema(description = "Razón social", example = "Biblioteca 1 S.A.C.")
        @NotBlank
        String razonSocial,

        @Schema(description = "Teléfono de la biblioteca", example = "987654321")
        @NotBlank
        String telefonoBiblioteca,

        @Schema(description = "ID del país", example = "24")
        @NotBlank
        Long paisID,

        @Schema(description = "Departamento", example = "Lima")
        @NotBlank
        String departamento,

        @Schema(description = "Distrito", example = "Villa María del Triunfo")
        @NotBlank
        String distrito,

        @Schema(description = "Referencias", example = "Calle 2")
        @NotBlank
        String referencias,

        @Schema(description = "Correo electrónico", example = "biblioteca1@gmail.com")
        @NotBlank
        String email,

        @Schema(description = "Contraseña", example = "123456abcdef")
        @NotBlank
        String contrasenia
) {}
