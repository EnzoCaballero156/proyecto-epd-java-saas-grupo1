package com.pe.idat.saas_libros.saas_libros.service;

import com.pe.idat.saas_libros.saas_libros.entity.*;
import com.pe.idat.saas_libros.saas_libros.repository.PaisRepository;
import com.pe.idat.saas_libros.saas_libros.repository.PersonaRepository;
import com.pe.idat.saas_libros.saas_libros.repository.UbicacionRepository;
import com.pe.idat.saas_libros.saas_libros.repository.UsuarioRepository;
import com.pe.idat.saas_libros.saas_libros.request.LoginRequest;
import com.pe.idat.saas_libros.saas_libros.request.RegisterRequest;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UsuarioRepository usuarioRepository;
    private final PersonaRepository personaRepository;
    private final PaisRepository paisRepository;
    private final UbicacionRepository ubicacionRepository;

    public AuthService(
            UsuarioRepository usuarioRepository,
            PersonaRepository personaRepository,
            PaisRepository paisRepository,
            UbicacionRepository ubicacionRepository) {
        this.usuarioRepository = usuarioRepository;
        this.personaRepository = personaRepository;
        this.paisRepository = paisRepository;
        this.ubicacionRepository = ubicacionRepository;
    }

    public Usuario autenticar(LoginRequest request) {

        Persona persona = personaRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Credenciales incorrectas."));

        Usuario usuario = persona.getUsuario();

        Pais pais = persona.getUbicacion().getPais();
        if (!usuario.getContrasenia().equals(request.getPassword())
                || !pais.getNombre().equals(request.getPais())){
            throw new RuntimeException("Credenciales incorrectas.");
        }

        return usuario;
    }

    public Usuario registrar(RegisterRequest request) {
        if (personaRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("El correo electrónico ya está en uso.");
        }
        Pais pais = paisRepository.findById(request.getPaisID())
                .orElseThrow(() -> new RuntimeException("El país no existe."));

        Ubicacion ubicacion = new Ubicacion(pais, request.getDepartamento(), request.getDistrito(), request.getReferencias());
        ubicacionRepository.save(ubicacion);
        Persona persona = new Persona(ubicacion, request.getEmail(), request.getNombreUsuario(), request.getDni());
        Usuario usuario = new Usuario(persona, biblioteca, contrasenia);
        Biblioteca biblioteca = new Biblioteca(nombre, razon_social, telefono)
    }
}
