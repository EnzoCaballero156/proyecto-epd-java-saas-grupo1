package com.pe.idat.saas_libros.saas_libros.service;

import com.pe.idat.saas_libros.saas_libros.entity.Pais;
import com.pe.idat.saas_libros.saas_libros.entity.Persona;
import com.pe.idat.saas_libros.saas_libros.entity.Usuario;
import com.pe.idat.saas_libros.saas_libros.repository.PersonaRepository;
import com.pe.idat.saas_libros.saas_libros.repository.UsuarioRepository;
import com.pe.idat.saas_libros.saas_libros.request.LoginRequest;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UsuarioRepository usuarioRepository;
    private final PersonaRepository personaRepository;

    public AuthService(UsuarioRepository usuarioRepository, PersonaRepository personaRepository) {
        this.usuarioRepository = usuarioRepository;
        this.personaRepository = personaRepository;
    }

    public Usuario autenticar(LoginRequest request) {

        Persona persona = personaRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Credenciales incorrectas."));

        Usuario usuario = persona.getUsuario();
        Pais pais = persona.getUbicacion().getDistrito().getDepartamento().getPais();

        if (!usuario.getContrasenia().equals(request.getPassword())
                || !pais.getNombre().equals(request.getPais())){
            return null;
        }

        return usuario;
    }

    public Usuario registrar() {
        return null;
    }
}
