package com.pe.idat.saas_libros.saas_libros.modules.autor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/autor")
public class AutorController {
    private final AutorService autorService;

    public AutorController(AutorService autorService) {
        this.autorService = autorService;
    }

    @GetMapping
    public ResponseEntity<Object> obtenerAutores() {
        return ResponseEntity.ok(autorService.obtenerAutores());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> obtenerAutorPorID(@PathVariable Long id) {
        return ResponseEntity.ok(autorService.obtenerAutorPorID(id));
    }

    @PostMapping("/registrar")
    public ResponseEntity<Object> registrarAutor(@RequestBody RegistrarAutorRequest request) {
        return ResponseEntity.ok(autorService.registrarAutor(request));
    }
}
