package com.pe.idat.saas_libros.saas_libros.modules.pais;

import com.pe.idat.saas_libros.saas_libros.modules.autor.Autor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaisService {
    private final PaisRepository paisRepository;

    public PaisService(PaisRepository paisRepository) {
        this.paisRepository = paisRepository;
    }

    public Page<Pais> obtenerPaises(int pagina, int tamanio) {
        Pageable p = PageRequest.of(pagina, tamanio,
                Sort.by("nombre").ascending());
        return paisRepository.findAll(p);
    }

    public Pais obtenerPaisPorID(Long id) {
        return paisRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("El país no existe."));
    }
}
