package com.pe.idat.saas_libros.saas_libros.service;

import com.pe.idat.saas_libros.saas_libros.entity.Autor;
import com.pe.idat.saas_libros.saas_libros.entity.Pais;
import com.pe.idat.saas_libros.saas_libros.repository.AutorRepository;
import com.pe.idat.saas_libros.saas_libros.request.RegistrarAutorRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {
    private final AutorRepository autorRepository;
    private final PaisService paisService;

    public AutorService(
            AutorRepository autorRepository,
            PaisService paisService
    ) {
        this.autorRepository = autorRepository;
        this.paisService = paisService;
    }

    public List<Autor> obtenerAutores() {
        return autorRepository.findAll();
    }

    public Autor obtenerAutorPorID(Long id) {
        return autorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Autor no encontrado."));
    }

    public Autor registrarAutor(RegistrarAutorRequest request) {
        Pais pais = paisService.obtenerPaisPorID(request.getPaisID());

        Autor autor = new Autor(
                pais,
                request.getNombre(),
                request.getApellido(),
                request.getFechaNacimiento()
        );

        return autorRepository.save(autor);
    }
}
