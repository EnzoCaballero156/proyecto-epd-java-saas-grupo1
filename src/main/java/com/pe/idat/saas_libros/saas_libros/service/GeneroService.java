package com.pe.idat.saas_libros.saas_libros.service;

import com.pe.idat.saas_libros.saas_libros.entity.Genero;
import com.pe.idat.saas_libros.saas_libros.entity.Libro;
import com.pe.idat.saas_libros.saas_libros.repository.GeneroRepository;
import org.springframework.stereotype.Service;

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
                .orElseThrow(() -> new RuntimeException("Genero no encontrado."));
    }

    public List<Libro> obtenerLibrosPorGeneroID(Long id) {
        Genero genero = obtenerGeneroPorID(id);
        return genero.getLibros();
    }

    public Genero crearGenero(String nombre) {
        if (generoRepository.existsByNombre(nombre)) {
            throw new RuntimeException("El género ya existe.");
        }
        Genero genero = new Genero(nombre);
        return generoRepository.save(genero);
    }
}
