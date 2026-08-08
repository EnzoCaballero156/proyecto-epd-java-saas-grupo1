package com.pe.idat.saas_libros.saas_libros.modules.biblioteca;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class BibliotecaService {

    private final BibliotecaRepository bibliotecaRepository;

    public BibliotecaService(BibliotecaRepository bibliotecaRepository) {
        this.bibliotecaRepository = bibliotecaRepository;
    }

    public Biblioteca obtenerBibliotecaPorID(Long id) {
        return bibliotecaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Biblioteca no encontrada."));
    }

    public Biblioteca registrarBiblioteca(String nombre, String razonSocial, String telefono) {
        if (bibliotecaRepository.existsByRazonSocial(razonSocial)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe una biblioteca con la misma razón social.");
        }
        Biblioteca biblioteca = new Biblioteca(nombre, razonSocial, telefono);
        return bibliotecaRepository.save(biblioteca);
    }
}
