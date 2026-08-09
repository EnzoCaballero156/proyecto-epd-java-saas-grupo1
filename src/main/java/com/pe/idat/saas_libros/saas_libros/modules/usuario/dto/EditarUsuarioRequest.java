package com.pe.idat.saas_libros.saas_libros.modules.usuario.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(name = "EditarUsuarioRequest", description = "Datos para editar el usuario en sesión.")
public record EditarUsuarioRequest(
        @Schema(description = "Nuevo nombre de usuario", example = "José Ugarte")
        @NotBlank
        String nombreUsuario,

        @Schema(description = "Nuevo teléfono de usuario", example = "901020304")
        @NotBlank
        String telefonoUsuario,

        @Schema(description = "DNI", example = "76543210")
        @NotBlank
        String dni,

        @Schema(description = "Nuevo nombre de la biblioteca", example = "Biblioteca 2")
        @NotBlank
        String nombreBiblioteca,

        @Schema(description = "Razón social", example = "Biblioteca 2 S.A.C.")
        @NotBlank
        String razonSocial,

        @Schema(description = "Nuevo teléfono de la biblioteca", example = "940302010")
        @NotBlank
        String telefonoBiblioteca,

        @Schema(description = "ID del país", example = "24")
        @NotBlank
        Long paisID,

        @Schema(description = "Nuevo departamento", example = "Lima")
        @NotBlank
        String departamento,

        @Schema(description = "Nuevo distrito", example = "Villa el Salvador")
        @NotBlank
        String distrito,

        @Schema(description = "Nuevas referencias", example = "Calle 4")
        @NotBlank
        String referencias,

        @Schema(description = "Nuevo correo electrónico", example = "biblioteca2@gmail.com")
        @NotBlank
        String email,

        @Schema(description = "Nueva contraseña", example = "78910ghijk")
        @NotBlank
        String contrasenia
) {
    public EditarUsuarioRequest {
        nombreUsuario = (nombreUsuario != null && nombreUsuario.isBlank()) ? null : nombreUsuario;
        telefonoUsuario = (telefonoUsuario != null && telefonoUsuario.isBlank()) ? null : telefonoUsuario;
        dni = (dni != null && dni.isBlank()) ? null : dni;
        nombreBiblioteca = (nombreBiblioteca != null && nombreBiblioteca.isBlank()) ? null : nombreBiblioteca;
        razonSocial = (razonSocial != null && razonSocial.isBlank()) ? null : razonSocial;
        telefonoBiblioteca = (telefonoBiblioteca != null && telefonoBiblioteca.isBlank()) ? null : telefonoBiblioteca;
        departamento = (departamento != null && departamento.isBlank()) ? null : departamento;
        distrito = (distrito != null && distrito.isBlank()) ? null : distrito;
        referencias = (referencias != null && referencias.isBlank()) ? null : referencias;
        email = (email != null && email.isBlank()) ? null : email;
        contrasenia = (contrasenia != null && contrasenia.isBlank()) ? null : contrasenia;
    }
}
