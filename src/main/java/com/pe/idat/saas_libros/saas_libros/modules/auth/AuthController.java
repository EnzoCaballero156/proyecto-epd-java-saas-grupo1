package com.pe.idat.saas_libros.saas_libros.modules.auth;

import com.pe.idat.saas_libros.saas_libros.modules.auth.dto.AuthResponse;
import com.pe.idat.saas_libros.saas_libros.modules.auth.dto.LoginRequest;
import com.pe.idat.saas_libros.saas_libros.modules.auth.dto.RegisterRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/auth")
@Tag(name = "Autenticación", description = "Operaciones para autenticarse en el sistema.")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    @Operation(
            summary = "Registrarse",
            description = "Crea una nueva cuenta y genera un JWT para acceder a las diferentes operaciones."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cuenta creada correctamente."),
            @ApiResponse(responseCode = "409", description = "El correo electrónico ya está en uso.")
    })
    public ResponseEntity<AuthResponse> registrar(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.registrar(request));
    }

    @PostMapping("/login")
    @Operation(
            summary = "Iniciar sesión",
            description = "Autenticación mediante email, contraseña y el país, generando también un JWT."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Sesión iniciada correctamente."),
            @ApiResponse(responseCode = "401", description = "Email incorrecto / Credenciales incorrectas.")
    })
    public ResponseEntity<AuthResponse> iniciarSesion(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.autenticar(request));
    }
}
