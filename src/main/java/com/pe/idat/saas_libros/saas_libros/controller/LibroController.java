package com.pe.idat.saas_libros.saas_libros.controller;

import com.pe.idat.saas_libros.saas_libros.entity.Biblioteca;
import com.pe.idat.saas_libros.saas_libros.entity.Usuario;
import com.pe.idat.saas_libros.saas_libros.request.ActualizarStockRequest;
import com.pe.idat.saas_libros.saas_libros.request.RegistrarLibroRequest;
import com.pe.idat.saas_libros.saas_libros.service.InventarioService;
import com.pe.idat.saas_libros.saas_libros.service.LibroService;
import com.pe.idat.saas_libros.saas_libros.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/libros")
public class LibroController {
    private final LibroService libroService;
    private final InventarioService inventarioService;
    private final UsuarioService usuarioService;

    public LibroController(LibroService libroService, InventarioService inventarioService, UsuarioService usuarioService) {
        this.libroService = libroService;
        this.inventarioService = inventarioService;
        this.usuarioService = usuarioService;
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
    public ResponseEntity<Object> obtenerInventario(@PathVariable Long usuarioID) {
        Usuario usuario = usuarioService.obtenerUsuarioPorID(usuarioID);
        Biblioteca biblioteca = usuario.getBiblioteca();
        return ResponseEntity.ok(inventarioService.obtenerInventarioPorBibliotecaID(biblioteca.getId()));
    }

    @PostMapping("/publicar")
    public ResponseEntity<Object> registrarLibro(@RequestBody RegistrarLibroRequest request) {
        return ResponseEntity.ok(inventarioService.registrarLibro(request));
    }

    @PatchMapping("/{id}/actualizar-stock")
    public ResponseEntity<Object> actualizarStock(@PathVariable Long id, @RequestBody ActualizarStockRequest request) {
        return ResponseEntity.ok(inventarioService.actualizarStock(id, request));
    }

    @DeleteMapping("/{id}/eliminar")
    public ResponseEntity<Object> eliminarLibro(@PathVariable Long id, @RequestBody Long bibliotecaID) {
        return ResponseEntity.ok(inventarioService.eliminarLibro(id, bibliotecaID));
    }
}
