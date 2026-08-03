package com.pe.idat.saas_libros.saas_libros.service;

import com.pe.idat.saas_libros.saas_libros.entity.Biblioteca;
import com.pe.idat.saas_libros.saas_libros.entity.BibliotecaLibro;
import com.pe.idat.saas_libros.saas_libros.entity.Libro;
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

    public BibliotecaLibro registrarInventario(Biblioteca biblioteca, Libro libro, Integer stock) {
        BibliotecaLibro inventario = new BibliotecaLibro(
                biblioteca,
                libro,
                stock
        );

        return bibliotecaLibroRepository.save(inventario);
    }

    public BibliotecaLibro obtenerRegistroPorBibliotecaIdYLibroId(Long bibliotecaID, Long libroID) {
        return bibliotecaLibroRepository
                .findByBibliotecaIdAndLibroId(bibliotecaID, libroID)
                .orElseThrow(() -> new RuntimeException("No autorizado."));
    }
}
