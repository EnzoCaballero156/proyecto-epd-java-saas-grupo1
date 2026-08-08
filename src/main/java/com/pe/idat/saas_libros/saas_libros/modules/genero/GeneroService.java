package com.pe.idat.saas_libros.saas_libros.modules.genero;

import com.pe.idat.saas_libros.saas_libros.modules.genero.dto.GeneroResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class GeneroService {
    private final GeneroRepository generoRepository;

    public GeneroService(GeneroRepository generoRepository) {
        this.generoRepository = generoRepository;
    }

    public List<Genero> obtenerGeneros() {
        return generoRepository.findAll();
    }

    public Genero obtenerGeneroPorID(Long id) {
        return generoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Genero no encontrado."));
    }

    public GeneroResponse formatResponse(Genero genero) {
        return new GeneroResponse(
                genero.getId(),
                genero.getNombre()
        );
    }
}
