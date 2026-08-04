package com.pe.idat.saas_libros.saas_libros.service;

import com.pe.idat.saas_libros.saas_libros.entity.Persona;
import com.pe.idat.saas_libros.saas_libros.entity.Ubicacion;
import com.pe.idat.saas_libros.saas_libros.repository.PersonaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonaService {
    private final PersonaRepository personaRepository;

    public PersonaService(PersonaRepository personaRepository) {
        this.personaRepository = personaRepository;
    }

    public List<Persona> obtenerPersonas() {
        return personaRepository.findAll();
    }

    public Persona obtenerPersonaPorID(Long id) {
        return personaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("La persona no existe."));
    }

    public Persona obtenerPersonaPorEmail(String email) {
        return personaRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email incorrecto."));
    }

    public Persona registrarPersona(Ubicacion ubicacion, String email, String nombre, String telefono, String dni) {
        if (personaRepository.existsByEmail(email)) {
            throw new RuntimeException("El correo electrónico ya está en uso.");
        }
        Persona persona = new Persona(ubicacion, email, nombre, telefono, dni);
        return personaRepository.save(persona);
    }

    public boolean eliminarPersona(Persona persona) {
        personaRepository.delete(persona);
        return true;
    }
}
