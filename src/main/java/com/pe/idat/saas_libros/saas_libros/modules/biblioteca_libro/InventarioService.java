package com.pe.idat.saas_libros.saas_libros.modules.biblioteca_libro;

import com.pe.idat.saas_libros.saas_libros.modules.biblioteca.Biblioteca;
import com.pe.idat.saas_libros.saas_libros.modules.biblioteca.BibliotecaService;
import com.pe.idat.saas_libros.saas_libros.modules.libro.Libro;
import com.pe.idat.saas_libros.saas_libros.modules.libro.ActualizarStockRequest;
import com.pe.idat.saas_libros.saas_libros.modules.libro.RegistrarLibroRequest;
import com.pe.idat.saas_libros.saas_libros.modules.libro.LibroService;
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

    public BibliotecaLibro registrarLibro(Long bibliotecaID, RegistrarLibroRequest request) {
        Biblioteca biblioteca = bibliotecaService.obtenerBibliotecaPorID(bibliotecaID);
        Libro libro = libroService.crearLibro(
                request.autorID(),
                request.anio(),
                request.precio(),
                request.titulo(),
                request.generos()
        );
        BibliotecaLibro inventario = new BibliotecaLibro(
                biblioteca,
                libro,
                request.stock()
        );
        return bibliotecaLibroRepository.save(inventario);
    }

    public BibliotecaLibro actualizarStock(Long libroID, Long bibliotecaID, ActualizarStockRequest request) {
        BibliotecaLibro inventario = obtenerRegistroPorBibliotecaIdYLibroId(bibliotecaID, libroID);
        inventario.setStock(request.stock());
        return bibliotecaLibroRepository.save(inventario);
    }

    public boolean eliminarLibro(Long libroID, Long bibliotecaID) {
        BibliotecaLibro inventario = obtenerRegistroPorBibliotecaIdYLibroId(bibliotecaID, libroID);
        bibliotecaLibroRepository.delete(inventario);
        return true;
    }
}
