package com.pe.idat.saas_libros.saas_libros.service;

import com.pe.idat.saas_libros.saas_libros.entity.BibliotecaLibro;
import com.pe.idat.saas_libros.saas_libros.repository.BibliotecaLibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventarioService {
    private final BibliotecaLibroRepository bibliotecaLibroRepository;

    public InventarioService(BibliotecaLibroRepository bibliotecaLibroRepository) {
        this.bibliotecaLibroRepository = bibliotecaLibroRepository;
    }

    public List<BibliotecaLibro> obtenerInventarioPorBibliotecaID(Long bibliotecaID) {
        return bibliotecaLibroRepository.findByBibliotecaId(bibliotecaID);
    }
}
