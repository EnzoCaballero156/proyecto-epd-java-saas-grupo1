package com.pe.idat.saas_libros.saas_libros.modules.ubicacion;

import com.pe.idat.saas_libros.saas_libros.modules.pais.Pais;
import org.springframework.stereotype.Service;

@Service
public class UbicacionService {
    private final UbicacionRepository ubicacionRepository;

    public UbicacionService(UbicacionRepository ubicacionRepository) {
        this.ubicacionRepository = ubicacionRepository;
    }

    public Ubicacion registrarUbicacion(Pais pais, String departamento, String distrito, String referencias) {
        Ubicacion ubicacion = new Ubicacion(pais, departamento, distrito, referencias);
        return ubicacionRepository.save(ubicacion);
    }
}
