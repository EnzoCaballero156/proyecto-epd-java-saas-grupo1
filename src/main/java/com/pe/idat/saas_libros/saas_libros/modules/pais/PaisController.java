package com.pe.idat.saas_libros.saas_libros.modules.pais;

import com.pe.idat.saas_libros.saas_libros.modules.pais.dto.PaisResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/paises")
@Tag(name = "Países", description = "Visualizar países.")
public class PaisController {
    private final PaisService paisService;

    public PaisController(PaisService paisService) {
        this.paisService = paisService;
    }

    @GetMapping
    @Operation(
            summary = "Obtener países",
            description = "Visualizar todos los países disponibles.",
            security = @SecurityRequirement(name = "AuthBearer")
    )
    @ApiResponse(responseCode = "200", description = "Se muestra una lista de países, por defecto 10 por página.")
    public ResponseEntity<Page<PaisResponse>> obtenerPaises(
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamanio
    ) {
        return ResponseEntity.ok(paisService.obtenerPaises(pagina, tamanio)
                .map(paisService::formatResponse));
    }
}
