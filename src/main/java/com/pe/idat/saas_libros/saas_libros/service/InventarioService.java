package com.pe.idat.saas_libros.saas_libros.service;

import com.pe.idat.saas_libros.saas_libros.entity.Biblioteca;
import com.pe.idat.saas_libros.saas_libros.entity.BibliotecaLibro;
import com.pe.idat.saas_libros.saas_libros.entity.Libro;
import com.pe.idat.saas_libros.saas_libros.repository.BibliotecaLibroRepository;
import com.pe.idat.saas_libros.saas_libros.request.ActualizarStockRequest;
import com.pe.idat.saas_libros.saas_libros.request.RegistrarLibroRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventarioService {
    private final BibliotecaLibroRepository bibliotecaLibroRepository;
    private final BibliotecaService bibliotecaService;
    private final LibroService libroService;

    public InventarioService(
            BibliotecaLibroRepository bibliotecaLibroRepository,
            BibliotecaService bibliotecaService,
            LibroService libroService
    ) {
        this.bibliotecaLibroRepository = bibliotecaLibroRepository;
        this.bibliotecaService = bibliotecaService;
        this.libroService = libroService;
    }

    public List<BibliotecaLibro> obtenerInventarioPorBibliotecaID(Long bibliotecaID) {
        return bibliotecaLibroRepository.findByBibliotecaId(bibliotecaID);
    }

    public BibliotecaLibro obtenerRegistroPorBibliotecaIdYLibroId(Long bibliotecaID, Long libroID) {
        return bibliotecaLibroRepository
                .findByBibliotecaIdAndLibroId(bibliotecaID, libroID)
                .orElseThrow(() -> new RuntimeException("No autorizado."));
    }

    public BibliotecaLibro registrarLibro(RegistrarLibroRequest request) {
        Biblioteca biblioteca = bibliotecaService.obtenerBibliotecaPorID(request.getBibliotecaID());
        Libro libro = libroService.crearLibro(
                request.getAutorID(),
                request.getAnio(),
                request.getPrecio(),
                request.getTitulo(),
                request.getGeneros()
        );
        BibliotecaLibro inventario = new BibliotecaLibro(
                biblioteca,
                libro,
                request.getStock()
        );
        return bibliotecaLibroRepository.save(inventario);
    }

    public BibliotecaLibro actualizarStock(Long id, ActualizarStockRequest request) {
        BibliotecaLibro inventario = obtenerRegistroPorBibliotecaIdYLibroId(request.getBibliotecaID(), id);
        inventario.setStock(request.getStock());
        return bibliotecaLibroRepository.save(inventario);
    }

    public boolean eliminarLibro(Long id, Long bibliotecaID) {
        BibliotecaLibro inventario = obtenerRegistroPorBibliotecaIdYLibroId(bibliotecaID, id);
        bibliotecaLibroRepository.delete(inventario);
        return true;
    }
}
