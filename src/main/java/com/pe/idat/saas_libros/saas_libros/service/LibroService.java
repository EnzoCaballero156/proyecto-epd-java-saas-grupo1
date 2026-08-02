package com.pe.idat.saas_libros.saas_libros.service;

import com.pe.idat.saas_libros.saas_libros.entity.Usuario;
import com.pe.idat.saas_libros.saas_libros.request.EditarLibroRequest;
import com.pe.idat.saas_libros.saas_libros.request.RegistrarLibroRequest;
import com.pe.idat.saas_libros.saas_libros.entity.Libro;
import com.pe.idat.saas_libros.saas_libros.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroService {

    private final LibroRepository libroRepository;
    private final UsuarioService usuarioService;

    public LibroService(LibroRepository libroRepository, UsuarioService usuarioService) {
        this.libroRepository = libroRepository;
        this.usuarioService = usuarioService;
    }

    public List<Libro> obtenerLibros() {
        return libroRepository.findAll();
    }

    public Libro obtenerLibroPorID(Long id) {
        return libroRepository.findById(id).orElse(null);
    }

    public List<Libro> obtenerCatalogo(Long usuarioID) {
        return libroRepository.findAll()
                .stream()
                .filter(libro -> libro.getUsuario().getId().equals(usuarioID))
                .toList();
    }

    public Libro registrarLibro(RegistrarLibroRequest request) {
        Usuario usuario = usuarioService.obtenerUsuarioPorID(request.getUsuarioID());
        if (usuario == null) return null;

        Libro libro = new Libro(
                request.getStock(),
                request.getPrecio(),
                request.getAño(),
                request.getGenero(),
                request.getAutor(),
                request.getDescripcion(),
                request.getTitulo(),
                usuario
        );

        return libroRepository.save(libro);
    }

    public Libro editarLibro(Long id, EditarLibroRequest request) {

        Libro libro = libroRepository.findById(id).orElse(null);

        if (libro == null) {
            return null;
        }

        libro.setTitulo(request.getTitulo());
        libro.setDescripcion(request.getDescripcion());
        libro.setAutor(request.getAutor());
        libro.setGenero(request.getGenero());
        libro.setAño(request.getAño());
        libro.setPrecio(request.getPrecio());
        libro.setStock(request.getStock());

        return libroRepository.save(libro);
    }

    public boolean eliminarLibro(Long id) {

        if (!libroRepository.existsById(id)) {
            return false;
        }

        libroRepository.deleteById(id);
        return true;
    }
}
