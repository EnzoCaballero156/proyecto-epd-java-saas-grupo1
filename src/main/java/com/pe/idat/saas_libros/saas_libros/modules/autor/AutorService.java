package com.pe.idat.saas_libros.saas_libros.modules.autor;

import com.pe.idat.saas_libros.saas_libros.modules.autor.dto.AutorResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AutorService {
    private final AutorRepository autorRepository;

    public AutorService(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    public Page<Autor> obtenerAutores(int pagina, int tamanio) {
        Pageable p = PageRequest.of(pagina, tamanio,
                Sort.by("nombre").ascending());
        return autorRepository.findAll(p);
    }

    public Autor obtenerAutorPorID(Long id) {
        return autorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Autor no encontrado."));
    }

    public AutorResponse formatResponse(Autor autor) {
        return new AutorResponse(
                autor.getId(),
                autor.getNombre(),
                autor.getApellido(),
                autor.getFechaNacimiento(),
                autor.getPais().getNombre()
        );
    }
}
