package com.pe.idat.saas_libros.saas_libros.modules.biblioteca_libro;

import com.pe.idat.saas_libros.saas_libros.modules.biblioteca.Biblioteca;
import com.pe.idat.saas_libros.saas_libros.modules.biblioteca.BibliotecaService;
import com.pe.idat.saas_libros.saas_libros.modules.biblioteca_libro.dto.ActualizarStockRequest;
import com.pe.idat.saas_libros.saas_libros.modules.biblioteca_libro.dto.LibroInventarioResponse;
import com.pe.idat.saas_libros.saas_libros.modules.biblioteca_libro.dto.RegistrarLibroRequest;
import com.pe.idat.saas_libros.saas_libros.modules.genero.Genero;
import com.pe.idat.saas_libros.saas_libros.modules.libro.Libro;
import com.pe.idat.saas_libros.saas_libros.modules.libro.LibroService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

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

    public Page<BibliotecaLibro> obtenerInventarioPorBibliotecaID(Long bibliotecaID, int pagina, int tamanio) {
        Pageable p = PageRequest.of(pagina, tamanio,
                Sort.by("libro.titulo").ascending());
        return bibliotecaLibroRepository.findByBibliotecaId(bibliotecaID, p);
    }

    public Page<BibliotecaLibro> obtenerInventarioPorBibliotecaIDYGeneroID(
            Long bibliotecaID, Long generoID, int pagina, int tamanio
    ) {
        Pageable p = PageRequest.of(pagina, tamanio,
                Sort.by("libro.titulo").ascending());
        return bibliotecaLibroRepository.findByBibliotecaIdAndLibroGenerosId(bibliotecaID, generoID, p);
    }

    public BibliotecaLibro obtenerRegistroPorBibliotecaIDYLibroID(Long bibliotecaID, Long libroID) {
        return bibliotecaLibroRepository
                .findByBibliotecaIdAndLibroId(bibliotecaID, libroID)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado."));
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
        BibliotecaLibro inventario = obtenerRegistroPorBibliotecaIDYLibroID(bibliotecaID, libroID);
        inventario.setStock(request.stock());
        return bibliotecaLibroRepository.save(inventario);
    }

    public boolean eliminarLibro(Long libroID, Long bibliotecaID) {
        BibliotecaLibro inventario = obtenerRegistroPorBibliotecaIDYLibroID(bibliotecaID, libroID);
        bibliotecaLibroRepository.delete(inventario);
        return true;
    }

    public LibroInventarioResponse formatResponse(BibliotecaLibro registro) {
        return new LibroInventarioResponse(
                registro.getLibro().getTitulo(),
                registro.getLibro().getAnio(),
                registro.getLibro().getGeneros()
                        .stream()
                        .map(Genero::getNombre)
                        .toList(),
                registro.getLibro().getAutor().getNombre() + " " + registro.getLibro().getAutor().getApellido(),
                registro.getLibro().getPrecio(),
                registro.getStock()
        );
    }
}
