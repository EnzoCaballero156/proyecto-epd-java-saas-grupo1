package com.pe.idat.saas_libros.saas_libros.modules.autor;

import com.pe.idat.saas_libros.saas_libros.modules.pais.Pais;
import com.pe.idat.saas_libros.saas_libros.modules.pais.PaisService;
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
        Pais pais = paisService.obtenerPaisPorID(request.paisID());

        Autor autor = new Autor(
                pais,
                request.nombre(),
                request.apellido(),
                request.fechaNacimiento()
        );

        return autorRepository.save(autor);
    }
}
