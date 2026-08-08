package com.pe.idat.saas_libros.saas_libros.modules.autor;

import com.pe.idat.saas_libros.saas_libros.modules.autor.dto.RegistrarAutorRequest;
import org.springframework.data.domain.Page;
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
    public ResponseEntity<Page<Autor>> obtenerAutores(
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamanio
    ) {
        Page<Autor> autores = autorService.obtenerAutores(pagina, tamanio);
        return ResponseEntity.ok(autores);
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
