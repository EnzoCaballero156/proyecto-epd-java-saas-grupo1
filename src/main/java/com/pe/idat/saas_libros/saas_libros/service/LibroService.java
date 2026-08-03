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
    private final UsuarioService usuarioService;
    private final BibliotecaLibroRepository bibliotecaLibroRepository;
    private final AutorRepository autorRepository;
    private final PaisRepository paisRepository;
    private final GeneroRepository generoRepository;

    public LibroService(
            LibroRepository libroRepository,
            BibliotecaRepository bibliotecaRepository,
            UsuarioService usuarioService,
            BibliotecaLibroRepository bibliotecaLibroRepository,
            AutorRepository autorRepository,
            PaisRepository paisRepository,
            GeneroRepository generoRepository
    ) {
        this.libroRepository = libroRepository;
        this.bibliotecaRepository = bibliotecaRepository;
        this.usuarioService = usuarioService;
        this.bibliotecaLibroRepository = bibliotecaLibroRepository;
        this.autorRepository = autorRepository;
        this.paisRepository = paisRepository;
        this.generoRepository = generoRepository;
    }

    public List<Libro> obtenerLibros() {
        return libroRepository.findAll();
    }

    public Libro obtenerLibroPorID(Long id) {
        return libroRepository.findById(id).orElse(null);
    }

    public List<BibliotecaLibro> obtenerCatalogo(Long bibliotecaID) {
        return bibliotecaLibroRepository.findAll()
                .stream()
                .filter(catalogo -> catalogo.getBiblioteca().getId().equals(bibliotecaID))
                .toList();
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
                    .orElseThrow(() -> new RuntimeException("Genero no encontrado."));

            libro.getGeneros().add(genero);
        }

        Libro libroGuardado = libroRepository.save(libro);

        BibliotecaLibro inventario = new BibliotecaLibro(
                biblioteca,
                libroGuardado,
                request.getStock()
        );

        bibliotecaLibroRepository.save(inventario);

        return libroGuardado;
    }

    public BibliotecaLibro editarLibro(Long id, EditarLibroRequest request) {
        BibliotecaLibro inventario = bibliotecaLibroRepository
                .findByBibliotecaIdAndLibroId(request.getBibliotecaID(), id)
                .orElseThrow(() -> new RuntimeException("No autorizado."));

        inventario.setStock(request.getStock());

        return bibliotecaLibroRepository.save(inventario);
    }

    public boolean eliminarLibro(Long id) {

//        if (!libroRepository.existsById(id)) {
//            return false;
//        }
//
//        libroRepository.deleteById(id);
//        return true;
        return true;
    }
}
