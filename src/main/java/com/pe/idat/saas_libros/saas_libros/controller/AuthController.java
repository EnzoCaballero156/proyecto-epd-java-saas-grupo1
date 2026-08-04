package com.pe.idat.saas_libros.saas_libros.controller;

import com.pe.idat.saas_libros.saas_libros.request.LoginRequest;
import com.pe.idat.saas_libros.saas_libros.request.RegisterRequest;
import com.pe.idat.saas_libros.saas_libros.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<Object> registrar(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.registrar(request));
    }

    @PostMapping("/login")
    public ResponseEntity<Object> iniciarSesion(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.autenticar(request));
    }
}
