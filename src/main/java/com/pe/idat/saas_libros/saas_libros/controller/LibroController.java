package com.pe.idat.saas_libros.saas_libros.controller;

import com.pe.idat.saas_libros.saas_libros.request.ActualizarStockRequest;
import com.pe.idat.saas_libros.saas_libros.request.RegistrarLibroRequest;
import com.pe.idat.saas_libros.saas_libros.service.LibroService;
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

    @GetMapping("/user/{usuarioID}")
    public ResponseEntity<Object> obtenerCatalogo(@PathVariable Long usuarioID) {
        return ResponseEntity.ok(libroService.obtenerCatalogo(usuarioID));
    }

    @PostMapping("/publicar")
    public ResponseEntity<Object> registrarLibro(@RequestBody RegistrarLibroRequest request) {
        return ResponseEntity.ok(libroService.registrarLibro(request));
    }

    @PutMapping("/editar/{id}")
    public ResponseEntity<Object> editarLibro(@PathVariable Long id, @RequestBody ActualizarStockRequest request) {
        return ResponseEntity.ok(libroService.editarLibro(id, request));
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Object> eliminarLibro(@PathVariable Long id) {
        return ResponseEntity.ok(libroService.eliminarLibro(id));
    }
}
