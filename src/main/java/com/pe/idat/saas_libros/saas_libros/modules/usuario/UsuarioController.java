package com.pe.idat.saas_libros.saas_libros.modules.usuario;

import com.pe.idat.saas_libros.saas_libros.modules.usuario.dto.EditarUsuarioRequest;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/users")
public class UsuarioController {
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public ResponseEntity<Object> obtenerUsuarios() {
        return ResponseEntity.ok(usuarioService.obtenerUsuarios());
    }

    @PutMapping("/editar")
    public ResponseEntity<Object> editarUsuario(@RequestBody EditarUsuarioRequest request, HttpServletRequest httpRequest) {
        Long usuarioID = (Long) httpRequest.getAttribute("usuarioID");
        return ResponseEntity.ok(usuarioService.editarUsuario(usuarioID, request));
    }

    @DeleteMapping("/eliminar")
    public ResponseEntity<Object> eliminarUsuario(HttpServletRequest httpRequest) {
        Long usuarioID = (Long) httpRequest.getAttribute("usuarioID");
        return ResponseEntity.ok(usuarioService.eliminarUsuario(usuarioID));
    }
}
