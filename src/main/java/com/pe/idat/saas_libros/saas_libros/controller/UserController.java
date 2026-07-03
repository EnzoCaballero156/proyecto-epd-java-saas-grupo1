package com.pe.idat.saas_libros.saas_libros.controller;

import com.pe.idat.saas_libros.saas_libros.dto.EditarUsuarioDTO;
import com.pe.idat.saas_libros.saas_libros.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<Object> obtenerUsuarios() {
        return ResponseEntity.ok(userService.obtenerUsuarios());
    }

    @PutMapping("/editar/{id}")
    public ResponseEntity<Object> editarUsuario(@PathVariable Long id, @RequestBody EditarUsuarioDTO dto) {
        return ResponseEntity.ok(userService.editarUsuario(id, dto));
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Object> eliminarUsuario(@PathVariable Long id) {
        return ResponseEntity.ok(userService.eliminarUsuario(id));
    }
}
