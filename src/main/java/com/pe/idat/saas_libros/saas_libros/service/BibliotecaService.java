package com.pe.idat.saas_libros.saas_libros.service;

import com.pe.idat.saas_libros.saas_libros.entity.Biblioteca;
import com.pe.idat.saas_libros.saas_libros.repository.BibliotecaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BibliotecaService {

    private final BibliotecaRepository bibliotecaRepository;

    public BibliotecaService(BibliotecaRepository bibliotecaRepository) {
        this.bibliotecaRepository = bibliotecaRepository;
    }

    public List<Biblioteca> obtenerBibliotecas() {
        return bibliotecaRepository.findAll();
    }

    public Biblioteca obtenerBibliotecaPorID(Long id) {
        return bibliotecaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Biblioteca no encontrada."));
    }

    public Biblioteca registrarBiblioteca(String nombre, String razonSocial, String telefono) {
        if (bibliotecaRepository.existsByRazonSocial(razonSocial)) {
            throw new RuntimeException("Ya existe una biblioteca con la misma razón social.");
        }
        Biblioteca biblioteca = new Biblioteca(nombre, razonSocial, telefono);
        return bibliotecaRepository.save(biblioteca);
    }

    public boolean eliminarBiblioteca(Biblioteca biblioteca) {
        bibliotecaRepository.delete(biblioteca);
        return true;
    }
}
