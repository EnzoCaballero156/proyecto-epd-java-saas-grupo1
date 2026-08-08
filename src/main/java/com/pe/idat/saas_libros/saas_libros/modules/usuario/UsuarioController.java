package com.pe.idat.saas_libros.saas_libros.modules.usuario;

import com.pe.idat.saas_libros.saas_libros.modules.persona.PersonaService;
import com.pe.idat.saas_libros.saas_libros.modules.usuario.dto.EditarUsuarioRequest;
import com.pe.idat.saas_libros.saas_libros.modules.usuario.dto.UsuarioResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/users")
@Tag(name = "Opciones de usuario", description = "Editar datos o eliminar usuario en sesión.")
public class UsuarioController {
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PutMapping("/editar")
    @Operation(
            summary = "Editar usuario",
            description = "Editar información del usuario en sesión.",
            security = @SecurityRequirement(name = "AuthBearer")
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuario editado correctamente."),
            @ApiResponse(responseCode = "409", description = "El nuevo correo ingresado ya está en uso.")
    })
    public ResponseEntity<UsuarioResponse> editarUsuario(@RequestBody EditarUsuarioRequest request, HttpServletRequest httpRequest) {
        Long usuarioID = (Long) httpRequest.getAttribute("usuarioID");
        Usuario usuarioEditado = usuarioService.editarUsuario(usuarioID, request);
        return ResponseEntity.ok(usuarioService.formatResponse(usuarioEditado));
    }

    @DeleteMapping("/eliminar")
    @Operation(
            summary = "Eliminar usuario",
            description = "Eliminar usuario en sesión.",
            security = @SecurityRequirement(name = "AuthBearer")
    )
    @ApiResponse(responseCode = "200", description = "Usuario eliminado correctamente.")
    public ResponseEntity<Object> eliminarUsuario(HttpServletRequest httpRequest) {
        Long usuarioID = (Long) httpRequest.getAttribute("usuarioID");
        return ResponseEntity.ok(usuarioService.eliminarUsuario(usuarioID));
    }
}
