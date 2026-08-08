package com.pe.idat.saas_libros.saas_libros.modules.persona;

import com.pe.idat.saas_libros.saas_libros.modules.ubicacion.Ubicacion;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class PersonaService {
    private final PersonaRepository personaRepository;

    public PersonaService(PersonaRepository personaRepository) {
        this.personaRepository = personaRepository;
    }

    public Persona obtenerPersonaPorEmail(String email) {
        return personaRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Email incorrecto."));
    }

    public boolean personaExistePorEmail(String email) {
        return personaRepository.existsByEmail(email);
    }

    public Persona registrarPersona(Ubicacion ubicacion, String email, String nombre, String telefono, String dni) {
        if (personaRepository.existsByEmail(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El correo electrónico ya está en uso.");
        }
        Persona persona = new Persona(ubicacion, email, nombre, telefono, dni);
        return personaRepository.save(persona);
    }
}
