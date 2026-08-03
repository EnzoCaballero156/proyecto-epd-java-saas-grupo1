package com.pe.idat.saas_libros.saas_libros.service;

import com.pe.idat.saas_libros.saas_libros.entity.*;
import com.pe.idat.saas_libros.saas_libros.repository.*;
import com.pe.idat.saas_libros.saas_libros.request.EditarLibroRequest;
import com.pe.idat.saas_libros.saas_libros.request.RegistrarLibroRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {

    private final LibroRepository libroRepository;
    private final BibliotecaRepository bibliotecaRepository;
    private final BibliotecaLibroRepository bibliotecaLibroRepository;
    private final InventarioService inventarioService;
    private final AutorRepository autorRepository;
    private final GeneroRepository generoRepository;

    public LibroService(
            LibroRepository libroRepository,
            BibliotecaRepository bibliotecaRepository,
            BibliotecaLibroRepository bibliotecaLibroRepository,
            InventarioService inventarioService,
            AutorRepository autorRepository,
            GeneroRepository generoRepository
    ) {
        this.libroRepository = libroRepository;
        this.bibliotecaRepository = bibliotecaRepository;
        this.bibliotecaLibroRepository = bibliotecaLibroRepository;
        this.inventarioService = inventarioService;
        this.autorRepository = autorRepository;
        this.generoRepository = generoRepository;
    }

    public List<Libro> obtenerLibros() {
        return libroRepository.findAll();
    }

    public Libro obtenerLibroPorID(Long id) {
        return libroRepository.findById(id).orElse(null);
    }

    public Libro registrarLibro(RegistrarLibroRequest request) {
        Biblioteca biblioteca = bibliotecaRepository.findById(request.getBibliotecaID())
                .orElseThrow(() -> new RuntimeException("Biblioteca no existe."));
        Autor autor = autorRepository.findById(request.getAutorID())
                .orElseThrow(() -> new RuntimeException("Autor no existe."));

        Libro libro = new Libro(
                autor,
                request.getAnio(),
                request.getPrecio(),
                request.getTitulo()
        );

        for (Long generoID : request.getGeneros()) {
            Genero genero = generoRepository.findById(generoID)
                    .orElseThrow(() -> new RuntimeException("Género no encontrado."));
            libro.getGeneros().add(genero);
        }

        Libro libroGuardado = libroRepository.save(libro);
        inventarioService.registrarInventario(biblioteca, libroGuardado, request.getStock());
        return libroGuardado;
    }

    public BibliotecaLibro editarLibro(Long id, EditarLibroRequest request) {
        BibliotecaLibro inventario = inventarioService.obtenerRegistroPorBibliotecaIdYLibroId(request.getBibliotecaID(), id);
        inventario.setStock(request.getStock());
        return bibliotecaLibroRepository.save(inventario);
    }

    public boolean eliminarLibro(Long id, Long bibliotecaID) {
        BibliotecaLibro inventario = inventarioService.obtenerRegistroPorBibliotecaIdYLibroId(bibliotecaID, id);
        bibliotecaLibroRepository.delete(inventario);
        return true;
    }
}
