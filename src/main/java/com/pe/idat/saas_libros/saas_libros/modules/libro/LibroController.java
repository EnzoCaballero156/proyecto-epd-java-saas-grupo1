package com.pe.idat.saas_libros.saas_libros.modules.libro;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/libros")
public class LibroController {
    private final LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    @GetMapping
    public ResponseEntity<Object> obtenerLibros() {
        return ResponseEntity.ok(libroService.obtenerLibros());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> obtenerLibroPorID(@PathVariable Long id) {
        return ResponseEntity.ok(libroService.obtenerLibroPorID(id));
    }
}
