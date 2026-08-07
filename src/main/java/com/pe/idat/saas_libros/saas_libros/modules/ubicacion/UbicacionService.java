package com.pe.idat.saas_libros.saas_libros.modules.ubicacion;

import com.pe.idat.saas_libros.saas_libros.modules.pais.Pais;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UbicacionService {
    private final UbicacionRepository ubicacionRepository;

    public UbicacionService(UbicacionRepository ubicacionRepository) {
        this.ubicacionRepository = ubicacionRepository;
    }

    public List<Ubicacion> obtenerUbicaciones() {
        return ubicacionRepository.findAll();
    }

    public Ubicacion obtenerUbicacionPorID(Long id) {
        return ubicacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ubicación no encontrada."));
    }

    public Ubicacion registrarUbicacion(Pais pais, String departamento, String distrito, String referencias) {
        Ubicacion ubicacion = new Ubicacion(pais, departamento, distrito, referencias);
        return ubicacionRepository.save(ubicacion);
    }
}
