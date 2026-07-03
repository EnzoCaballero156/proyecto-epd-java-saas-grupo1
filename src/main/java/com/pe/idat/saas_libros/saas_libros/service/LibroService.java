package com.pe.idat.saas_libros.saas_libros.service;

import com.pe.idat.saas_libros.saas_libros.dto.EditarLibroDTO;
import com.pe.idat.saas_libros.saas_libros.entity.Libro;
import com.pe.idat.saas_libros.saas_libros.entity.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LibroService {
    private final List<Libro> listaLibros = new ArrayList<>();
    private final UserService userService;

    public LibroService(UserService userService) {
        this.userService = userService;
    }

    public List<Libro> obtenerLibros() {
        return listaLibros;
    }

    public Libro obtenerLibroPorID(Long id) {
        return listaLibros.stream()
                .filter(libro -> libro.getId().equals(id))
                .findFirst().orElse(null);
    }

    public List<Libro> obtenerCatalogo(Long usuarioID) {
        User usuarioEncontrado = userService.obtenerUsuarioPorID(usuarioID);
        if (usuarioEncontrado == null) return null;
        return usuarioEncontrado.getCatalogo();
    }

    public Libro registrarLibro(Libro libro) {
        User usuarioEncontrado = userService.obtenerUsuarioPorID(libro.getUsuarioID());
        if (usuarioEncontrado == null) return null;

        listaLibros.add(libro);
        usuarioEncontrado.getCatalogo().add(libro);
        return libro;
    }

    public Libro editarLibro(Long id, EditarLibroDTO dto) {
        Libro libroEncontrado = obtenerLibroPorID(id);
        if (libroEncontrado == null) return null;

        libroEncontrado.setTitulo(dto.getTitulo());
        libroEncontrado.setDescripcion(dto.getDescripcion());
        libroEncontrado.setAutor(dto.getAutor());
        libroEncontrado.setGenero(dto.getGenero());
        libroEncontrado.setAño(dto.getAño());
        libroEncontrado.setPrecio(dto.getPrecio());
        libroEncontrado.setStock(dto.getStock());

        return libroEncontrado;
    }

    public boolean eliminarLibro(Long id) {
        Libro libroEncontrado = obtenerLibroPorID(id);
        if (libroEncontrado == null) return false;

        User usuario = userService.obtenerUsuarioPorID(libroEncontrado.getUsuarioID());
        usuario.getCatalogo().remove(libroEncontrado);
        listaLibros.remove(libroEncontrado);
        return true;
    }
}
