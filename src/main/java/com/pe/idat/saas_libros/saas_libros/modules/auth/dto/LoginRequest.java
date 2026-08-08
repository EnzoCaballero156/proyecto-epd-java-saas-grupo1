package com.pe.idat.saas_libros.saas_libros.modules.auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(name = "LoginRequest", description = "Datos para iniciar sesión")
public record LoginRequest(
        @Schema(description = "Correo electrónico", example = "biblioteca1@gmail.com")
        @NotBlank
        String email,

        @Schema(description = "Contraseña", example = "123456abcdef")
        @NotBlank
        String contrasenia,

        @Schema(description = "País del usuario", example = "Perú")
        @NotBlank
        String pais
) {}
