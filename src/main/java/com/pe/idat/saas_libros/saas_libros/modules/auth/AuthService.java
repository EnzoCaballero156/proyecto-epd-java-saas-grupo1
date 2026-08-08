package com.pe.idat.saas_libros.saas_libros.modules.auth;

import com.pe.idat.saas_libros.saas_libros.modules.auth.dto.AuthResponse;
import com.pe.idat.saas_libros.saas_libros.modules.auth.dto.LoginRequest;
import com.pe.idat.saas_libros.saas_libros.modules.auth.dto.RegisterRequest;
import com.pe.idat.saas_libros.saas_libros.modules.biblioteca.Biblioteca;
import com.pe.idat.saas_libros.saas_libros.modules.biblioteca.BibliotecaService;
import com.pe.idat.saas_libros.saas_libros.modules.pais.Pais;
import com.pe.idat.saas_libros.saas_libros.modules.persona.Persona;
import com.pe.idat.saas_libros.saas_libros.modules.persona.PersonaService;
import com.pe.idat.saas_libros.saas_libros.security.TokenService;
import com.pe.idat.saas_libros.saas_libros.modules.pais.PaisService;
import com.pe.idat.saas_libros.saas_libros.modules.ubicacion.Ubicacion;
import com.pe.idat.saas_libros.saas_libros.modules.ubicacion.UbicacionService;
import com.pe.idat.saas_libros.saas_libros.modules.usuario.Usuario;
import com.pe.idat.saas_libros.saas_libros.modules.usuario.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {
    private final UsuarioRepository usuarioRepository;
    private final PaisService paisService;
    private final UbicacionService ubicacionService;
    private final PersonaService personaService;
    private final BibliotecaService bibliotecaService;
    private final TokenService tokenService;
    private final PasswordEncoder encoder;

    public AuthService(
            UsuarioRepository usuarioRepository,
            PaisService paisService,
            UbicacionService ubicacionService,
            PersonaService personaService,
            BibliotecaService bibliotecaService,
            TokenService tokenService,
            PasswordEncoder encoder
    ) {
        this.usuarioRepository = usuarioRepository;
        this.paisService = paisService;
        this.ubicacionService = ubicacionService;
        this.personaService = personaService;
        this.bibliotecaService = bibliotecaService;
        this.tokenService = tokenService;
        this.encoder = encoder;
    }

    public AuthResponse autenticar(LoginRequest request) {
        Persona persona = personaService.obtenerPersonaPorEmail(request.email());

        Usuario usuario = persona.getUsuario();
        Pais pais = persona.getUbicacion().getPais();

        if (!encoder.matches(request.contrasenia(), usuario.getContrasenia())
                || !pais.getNombre().equals(request.pais())){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales incorrectas.");
        }

        String token = tokenService.generarToken(usuario);

        return new AuthResponse(token);
    }

    @Transactional
    public AuthResponse registrar(RegisterRequest request) {
        Pais pais = paisService.obtenerPaisPorID(request.paisID());

        Ubicacion ubicacion = ubicacionService.registrarUbicacion(pais, request.departamento(), request.distrito(), request.referencias());
        Persona persona = personaService.registrarPersona(ubicacion, request.email(), request.nombreUsuario(), request.telefonoUsuario(), request.dni());
        Biblioteca biblioteca = bibliotecaService.registrarBiblioteca(request.nombreBiblioteca(), request.razonSocial(), request.telefonoBiblioteca());

        String contraseniaHash = encoder.encode(request.contrasenia());
        Usuario usuario = new Usuario(persona, biblioteca, contraseniaHash);
        usuarioRepository.save(usuario);

        String token = tokenService.generarToken(usuario);

        return new AuthResponse(token);
    }
}
