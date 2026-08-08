package com.pe.idat.saas_libros.saas_libros.modules.genero;

import com.pe.idat.saas_libros.saas_libros.modules.genero.dto.NombreRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/genero")
public class GeneroController {
    private final GeneroService generoService;

    public GeneroController(GeneroService generoService) {
        this.generoService = generoService;
    }

    @GetMapping
    public ResponseEntity<Object> obtenerGeneros() {
        return ResponseEntity.ok(generoService.obtenerGeneros());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> obtenerGeneroPorID(@PathVariable Long id) {
        return ResponseEntity.ok(generoService.obtenerGeneroPorID(id));
    }

    @GetMapping("/{id}/libros")
    public ResponseEntity<Object> obtenerLibrosPorGeneroID(@PathVariable Long id) {
        return ResponseEntity.ok(generoService.obtenerLibrosPorGeneroID(id));
    }

    @PostMapping("/registrar")
    public ResponseEntity<Object> crearGenero(@RequestBody NombreRequest request) {
        return ResponseEntity.ok(generoService.crearGenero(request.nombre()));
    }
}
