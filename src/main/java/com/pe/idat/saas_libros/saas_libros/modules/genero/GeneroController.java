package com.pe.idat.saas_libros.saas_libros.modules.genero;

import com.pe.idat.saas_libros.saas_libros.modules.genero.dto.GeneroResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/genero")
@Tag(name = "Generos", description = "Visualizar géneros disponibles.")
public class GeneroController {
    private final GeneroService generoService;

    public GeneroController(GeneroService generoService) {
        this.generoService = generoService;
    }

    @GetMapping
    @Operation(
            summary = "Obtener géneros",
            description = "Visualizar todos los géneros disponibles.",
            security = @SecurityRequirement(name = "AuthBearer")
    )
    @ApiResponse(responseCode = "200", description = "Se devuelve una lista de géneros disponibles.")
    public ResponseEntity<List<GeneroResponse>> obtenerGeneros() {
        return ResponseEntity.ok(generoService.obtenerGeneros()
                .stream()
                .map(generoService::formatResponse)
                .toList());
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Obtener género por ID",
            description = "Obtener un género específico mediante su ID.",
            security = @SecurityRequirement(name = "AuthBearer")
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Se devuelve la información del género específicado por su ID."),
            @ApiResponse(responseCode = "404", description = "El género no existe.")
    })
    public ResponseEntity<GeneroResponse> obtenerGeneroPorID(@PathVariable Long id) {
        Genero genero = generoService.obtenerGeneroPorID(id);
        return ResponseEntity.ok(generoService.formatResponse(genero));
    }
}
