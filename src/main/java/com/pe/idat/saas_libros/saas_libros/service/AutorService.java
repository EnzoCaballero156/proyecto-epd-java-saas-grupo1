package com.pe.idat.saas_libros.saas_libros.service;

import com.pe.idat.saas_libros.saas_libros.entity.Autor;
import com.pe.idat.saas_libros.saas_libros.entity.Pais;
import com.pe.idat.saas_libros.saas_libros.repository.AutorRepository;
import com.pe.idat.saas_libros.saas_libros.repository.PaisRepository;
import com.pe.idat.saas_libros.saas_libros.request.RegistrarAutorRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {
    private final AutorRepository autorRepository;
    private final PaisRepository paisRepository;

    public AutorService(AutorRepository autorRepository, PaisRepository paisRepository) {
        this.autorRepository = autorRepository;
        this.paisRepository = paisRepository;
    }

    public List<Autor> obtenerAutores() {
        return autorRepository.findAll();
    }

    public Autor obtenerAutorPorID(Long id) {
        return autorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Autor no encontrado."));
    }

    public Autor registrarAutor(RegistrarAutorRequest request) {
        Pais pais = paisRepository.findById(request.getPaisID())
                .orElseThrow(() -> new RuntimeException("País no encontrado."));

        Autor autor = new Autor(
                pais,
                request.getNombre(),
                request.getApellido(),
                request.getFechaNacimiento()
        );

        return autorRepository.save(autor);
    }
}
