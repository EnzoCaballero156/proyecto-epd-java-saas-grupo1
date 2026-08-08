package com.pe.idat.saas_libros.saas_libros.modules.pais;

import com.pe.idat.saas_libros.saas_libros.modules.autor.Autor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/paises")
public class PaisController {
    private final PaisService paisService;

    public PaisController(PaisService paisService) {
        this.paisService = paisService;
    }

    @GetMapping
    public ResponseEntity<Page<Pais>> obtenerPaises(
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamanio
    ) {
        Page<Pais> paises = paisService.obtenerPaises(pagina, tamanio);
        return ResponseEntity.ok(paises);
    }
}
