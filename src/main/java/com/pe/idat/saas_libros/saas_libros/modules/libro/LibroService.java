package com.pe.idat.saas_libros.saas_libros.modules.libro;

import com.pe.idat.saas_libros.saas_libros.modules.autor.Autor;
import com.pe.idat.saas_libros.saas_libros.modules.autor.AutorService;
import com.pe.idat.saas_libros.saas_libros.modules.genero.Genero;
import com.pe.idat.saas_libros.saas_libros.modules.genero.GeneroService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroService {

    private final LibroRepository libroRepository;
    private final AutorService autorService;
    private final GeneroService generoService;

    public LibroService(
            LibroRepository libroRepository,
            AutorService autorService,
            GeneroService generoService
    ) {
        this.libroRepository = libroRepository;
        this.autorService = autorService;
        this.generoService = generoService;
    }

    public List<Libro> obtenerLibros() {
        return libroRepository.findAll();
    }

    public Libro obtenerLibroPorID(Long id) {
        return libroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado."));
    }

    public Libro crearLibro(Long autorID, String anio, Double precio, String titulo, List<Long> generos) {
        Autor autor = autorService.obtenerAutorPorID(autorID);
        Libro libro = new Libro(autor, anio, precio, titulo);

        for (Long generoID : generos) {
            Genero genero = generoService.obtenerGeneroPorID(generoID);
            libro.getGeneros().add(genero);
        }

        return libroRepository.save(libro);
    }
}