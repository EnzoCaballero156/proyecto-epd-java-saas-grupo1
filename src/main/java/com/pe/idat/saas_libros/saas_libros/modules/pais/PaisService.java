package com.pe.idat.saas_libros.saas_libros.modules.pais;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaisService {
    private final PaisRepository paisRepository;

    public PaisService(PaisRepository paisRepository) {
        this.paisRepository = paisRepository;
    }

    public List<Pais> obtenerPaises() {
        return paisRepository.findAll();
    }

    public Pais obtenerPaisPorID(Long id) {
        return paisRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("El país no existe."));
    }

    public Pais registrarPais(String nombre) {
        if (paisRepository.existsByNombre(nombre)) {
            throw new RuntimeException("El país ya existe.");
        }
        Pais pais = new Pais(nombre);
        return paisRepository.save(pais);
    }
}
