package com.pe.idat.saas_libros.saas_libros.modules.autor;

import com.pe.idat.saas_libros.saas_libros.modules.autor.dto.AutorResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/autor")
@Tag(name = "Autores", description = "Visualizar autores y su información.")
public class AutorController {
    private final AutorService autorService;

    public AutorController(AutorService autorService) {
        this.autorService = autorService;
    }

    @GetMapping
    @Operation(
            summary = "Obtener lista de autores",
            description = "Recibir lista paginada de autores disponibles.",
            security = @SecurityRequirement(name = "AuthBearer")
    )
    @ApiResponse(responseCode = "200", description = "Se muestra una cantidad específica de autores, por defecto 10 por página.")
    public ResponseEntity<Page<AutorResponse>> obtenerAutores(
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamanio
    ) {
        return ResponseEntity.ok(autorService.obtenerAutores(pagina, tamanio)
                .map(autorService::formatResponse));
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Obtener autor por su ID",
            description = "Muestra la información de un autor especificado por su ID.",
            security = @SecurityRequirement(name = "AuthBearer")
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Se devuelve la información del autor."),
            @ApiResponse(responseCode = "404", description = "El autor no existe.")
    })
    public ResponseEntity<AutorResponse> obtenerAutorPorID(@PathVariable Long id) {
        Autor autor = autorService.obtenerAutorPorID(id);
        return ResponseEntity.ok(autorService.formatResponse(autor));
    }
}
