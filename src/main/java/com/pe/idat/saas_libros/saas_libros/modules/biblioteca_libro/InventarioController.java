package com.pe.idat.saas_libros.saas_libros.modules.biblioteca_libro;

import com.pe.idat.saas_libros.saas_libros.modules.biblioteca_libro.dto.ActualizarStockRequest;
import com.pe.idat.saas_libros.saas_libros.modules.biblioteca_libro.dto.LibroInventarioResponse;
import com.pe.idat.saas_libros.saas_libros.modules.biblioteca_libro.dto.RegistrarLibroRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/inventario")
@Tag(name = "Gestión de inventario", description = "Visualizar inventario, añadir, eliminar libros y actualizar stock.")
public class InventarioController {
    private final InventarioService inventarioService;

    public InventarioController(InventarioService inventarioService) {
        this.inventarioService = inventarioService;
    }

    @GetMapping
    @Operation(
            summary = "Obtener inventario",
            description = "Devuelve los libros que contiene la biblioteca en sesión.",
            security = @SecurityRequirement(name = "AuthBearer")
    )
    @ApiResponse(responseCode = "200", description = "Devuelve la lista de libros paginada.")
    public ResponseEntity<Page<LibroInventarioResponse>> obtenerInventario(
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamanio,
            HttpServletRequest httpRequest
    ) {
        Long bibliotecaID = (Long) httpRequest.getAttribute("bibliotecaID");
        return ResponseEntity.ok(inventarioService.obtenerInventarioPorBibliotecaID(
                bibliotecaID, pagina, tamanio
        ).map(inventarioService::formatResponse));
    }

    @GetMapping("/genero/{generoID}")
    @Operation(
            summary = "Obtener inventario por género de libro",
            description = "Visualizar los libros que contiene la biblioteca en sesión filtrados por género.",
            security = @SecurityRequirement(name = "AuthBearer")
    )
    @ApiResponse(responseCode = "200", description = "Devuelve la lista de libros paginada.")
    public ResponseEntity<Page<LibroInventarioResponse>> obtenerInventarioPorGeneroLibro(
            @PathVariable Long generoID,
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamanio,
            HttpServletRequest httpRequest
    ) {
        Long bibliotecaID = (Long) httpRequest.getAttribute("bibliotecaID");
        return ResponseEntity.ok(inventarioService.obtenerInventarioPorBibliotecaIDYGeneroID(
                bibliotecaID, generoID, pagina, tamanio
        ).map(inventarioService::formatResponse));
    }

    @PostMapping("/registrar-libro")
    @Operation(
            summary = "Registrar libro",
            description = "Subir un libro al inventario de la biblioteca en sesión.",
            security = @SecurityRequirement(name = "AuthBearer")
    )
    @ApiResponse(responseCode = "200", description = "El libro se registra en el inventario de la biblioteca autenticada. Se devuelve la información del libro registrado.")
    public ResponseEntity<LibroInventarioResponse> registrarLibro(@RequestBody RegistrarLibroRequest request, HttpServletRequest httpRequest) {
        Long bibliotecaID = (Long) httpRequest.getAttribute("bibliotecaID");
        BibliotecaLibro nuevoLibro = inventarioService.registrarLibro(bibliotecaID, request);
        return ResponseEntity.ok(inventarioService.formatResponse(nuevoLibro));
    }

    @PatchMapping("/{id}/actualizar-stock")
    @Operation(
            summary = "Actualizar stock",
            description = "Actualizar stock de un libro por su ID.",
            security = @SecurityRequirement(name = "AuthBearer")
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Se actualiza el stock del libro seleccionado."),
            @ApiResponse(responseCode = "404", description = "El libro no existe o no se encuentra.")
    })
    public ResponseEntity<LibroInventarioResponse> actualizarStock(@PathVariable Long id, @RequestBody ActualizarStockRequest request, HttpServletRequest httpRequest) {
        Long bibliotecaID = (Long) httpRequest.getAttribute("bibliotecaID");
        BibliotecaLibro libroActualizado = inventarioService.actualizarStock(id, bibliotecaID, request);
        return ResponseEntity.ok(inventarioService.formatResponse(libroActualizado));
    }

    @DeleteMapping("/{id}/eliminar")
    @Operation(
            summary = "Eliminar libro",
            description = "Eliminar un libro seleccionado por su ID.",
            security = @SecurityRequirement(name = "AuthBearer")
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "El libro fue eliminado."),
            @ApiResponse(responseCode = "404", description = "El libro no existe o no se encuentra.")
    })
    public ResponseEntity<Object> eliminarLibro(@PathVariable Long id, HttpServletRequest httpRequest) {
        Long bibliotecaID = (Long) httpRequest.getAttribute("bibliotecaID");
        return ResponseEntity.ok(inventarioService.eliminarLibro(id, bibliotecaID));
    }
}
