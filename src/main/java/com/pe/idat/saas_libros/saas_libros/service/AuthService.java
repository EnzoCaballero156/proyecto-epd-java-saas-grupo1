package com.pe.idat.saas_libros.saas_libros.service;

import com.pe.idat.saas_libros.saas_libros.entity.*;
import com.pe.idat.saas_libros.saas_libros.repository.*;
import com.pe.idat.saas_libros.saas_libros.request.LoginRequest;
import com.pe.idat.saas_libros.saas_libros.request.RegisterRequest;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UsuarioRepository usuarioRepository;
    private final PaisService paisService;
    private final UbicacionService ubicacionService;
    private final PersonaService personaService;
    private final BibliotecaService bibliotecaService;

    public AuthService(
            UsuarioRepository usuarioRepository,
            PaisService paisService,
            UbicacionService ubicacionService,
            PersonaService personaService,
            BibliotecaService bibliotecaService
    ) {
        this.usuarioRepository = usuarioRepository;
        this.paisService = paisService;
        this.ubicacionService = ubicacionService;
        this.personaService = personaService;
        this.bibliotecaService = bibliotecaService;
    }

    public Usuario autenticar(LoginRequest request) {
        Persona persona = personaService.obtenerPersonaPorEmail(request.getEmail());

        Usuario usuario = persona.getUsuario();

        Pais pais = persona.getUbicacion().getPais();
        if (!usuario.getContrasenia().equals(request.getPassword())
                || !pais.getNombre().equals(request.getPais())){
            throw new RuntimeException("Credenciales incorrectas.");
        }

        return usuario;
    }

    @Transactional
    public Usuario registrar(RegisterRequest request) {
        Pais pais = paisService.obtenerPaisPorID(request.getPaisID());

        Ubicacion ubicacion = ubicacionService.registrarUbicacion(pais, request.getDepartamento(), request.getDistrito(), request.getReferencias());
        Persona persona = personaService.registrarPersona(ubicacion, request.getEmail(), request.getNombreUsuario(), request.getTelefonoUsuario(), request.getDni());
        Biblioteca biblioteca = bibliotecaService.registrarBiblioteca(request.getNombreBiblioteca(), request.getRazonSocial(), request.getTelefonoBiblioteca());

        Usuario usuario = new Usuario(persona, biblioteca, request.getContrasenia());
        return usuarioRepository.save(usuario);
    }
}
