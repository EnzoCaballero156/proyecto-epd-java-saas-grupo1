package com.pe.idat.saas_libros.saas_libros.modules.biblioteca_libro;

import com.pe.idat.saas_libros.saas_libros.modules.biblioteca_libro.dto.ActualizarStockRequest;
import com.pe.idat.saas_libros.saas_libros.modules.biblioteca_libro.dto.RegistrarLibroRequest;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/inventario")
public class InventarioController {
    private final InventarioService inventarioService;

    public InventarioController(InventarioService inventarioService) {
        this.inventarioService = inventarioService;
    }

    @GetMapping("/inventario")
    public ResponseEntity<Page<BibliotecaLibro>> obtenerInventario(
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamanio,
            HttpServletRequest httpRequest
    ) {
        Long bibliotecaID = (Long) httpRequest.getAttribute("bibliotecaID");
        Page<BibliotecaLibro> inventario = inventarioService.obtenerInventarioPorBibliotecaID(bibliotecaID, pagina, tamanio);
        return ResponseEntity.ok(inventario);
    }

    @PostMapping("/publicar")
    public ResponseEntity<Object> registrarLibro(@RequestBody RegistrarLibroRequest request, HttpServletRequest httpRequest) {
        Long bibliotecaID = (Long) httpRequest.getAttribute("bibliotecaID");
        return ResponseEntity.ok(inventarioService.registrarLibro(bibliotecaID, request));
    }

    @PatchMapping("/{id}/actualizar-stock")
    public ResponseEntity<Object> actualizarStock(@PathVariable Long id, @RequestBody ActualizarStockRequest request, HttpServletRequest httpRequest) {
        Long bibliotecaID = (Long) httpRequest.getAttribute("bibliotecaID");
        return ResponseEntity.ok(inventarioService.actualizarStock(id, bibliotecaID, request));
    }

    @DeleteMapping("/{id}/eliminar")
    public ResponseEntity<Object> eliminarLibro(@PathVariable Long id, HttpServletRequest httpRequest) {
        Long bibliotecaID = (Long) httpRequest.getAttribute("bibliotecaID");
        return ResponseEntity.ok(inventarioService.eliminarLibro(id, bibliotecaID));
    }
}
