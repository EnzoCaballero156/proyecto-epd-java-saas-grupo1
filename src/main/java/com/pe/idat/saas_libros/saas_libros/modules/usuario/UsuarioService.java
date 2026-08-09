package com.pe.idat.saas_libros.saas_libros.modules.usuario;

import com.pe.idat.saas_libros.saas_libros.modules.pais.Pais;
import com.pe.idat.saas_libros.saas_libros.modules.pais.PaisService;
import com.pe.idat.saas_libros.saas_libros.modules.persona.PersonaService;
import com.pe.idat.saas_libros.saas_libros.modules.usuario.dto.EditarUsuarioRequest;
import com.pe.idat.saas_libros.saas_libros.modules.usuario.dto.UsuarioResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PersonaService personaService;
    private final PaisService paisService;
    private final PasswordEncoder encoder;

    public UsuarioService(
            UsuarioRepository usuarioRepository,
            PersonaService personaService,
            PaisService paisService,
            PasswordEncoder encoder
    ) {
        this.usuarioRepository = usuarioRepository;
        this.personaService = personaService;
        this.paisService = paisService;
        this.encoder = encoder;
    }

    public Usuario obtenerUsuarioPorID(Long usuarioID) {
        return usuarioRepository.findById(usuarioID)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado."));
    }

    public Usuario editarUsuario(Long usuarioID, EditarUsuarioRequest request) {
        Usuario usuario = obtenerUsuarioPorID(usuarioID);

        if (personaService.personaExistePorEmail(request.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El correo electrónico ya está en uso.");
        }

        Pais pais = paisService.obtenerPaisPorID(request.paisID());

        usuario.getPersona().setNombre(Optional.ofNullable(request.nombreUsuario()).orElse(usuario.getPersona().getNombre()));
        usuario.getPersona().setTelefono(Optional.ofNullable(request.telefonoUsuario()).orElse(usuario.getPersona().getTelefono()));
        usuario.getPersona().setDni(Optional.ofNullable(request.dni()).orElse(usuario.getPersona().getDni()));
        usuario.getBiblioteca().setNombre(Optional.ofNullable(request.nombreBiblioteca()).orElse(usuario.getBiblioteca().getNombre()));
        usuario.getBiblioteca().setRazonSocial(Optional.ofNullable(request.razonSocial()).orElse(usuario.getBiblioteca().getRazonSocial()));
        usuario.getBiblioteca().setTelefono(Optional.ofNullable(request.telefonoBiblioteca()).orElse(usuario.getBiblioteca().getTelefono()));
        usuario.getPersona().getUbicacion().setPais(Optional.ofNullable(pais).orElse(usuario.getPersona().getUbicacion().getPais()));
        usuario.getPersona().getUbicacion().setDepartamento(Optional.ofNullable(request.departamento()).orElse(usuario.getPersona().getUbicacion().getDepartamento()));
        usuario.getPersona().getUbicacion().setDistrito(Optional.ofNullable(request.distrito()).orElse(usuario.getPersona().getUbicacion().getDistrito()));
        usuario.getPersona().getUbicacion().setReferencias(Optional.ofNullable(request.referencias()).orElse(usuario.getPersona().getUbicacion().getReferencias()));
        usuario.getPersona().setEmail(Optional.ofNullable(request.email()).orElse(usuario.getPersona().getEmail()));
        usuario.setContrasenia(request.contrasenia() == null ? usuario.getContrasenia() : encoder.encode(request.contrasenia()));

        return usuarioRepository.save(usuario);
    }

    public boolean eliminarUsuario(Long usuarioID) {
        if (!usuarioRepository.existsById(usuarioID)) return false;
        usuarioRepository.deleteById(usuarioID);
        return true;
    }

    public UsuarioResponse formatResponse(Usuario usuario) {
        return new UsuarioResponse(
                usuario.getPersona().getNombre(),
                usuario.getBiblioteca().getNombre(),
                usuario.getBiblioteca().getRazonSocial(),
                usuario.getPersona().getUbicacion().getPais().getNombre(),
                usuario.getPersona().getEmail()
        );
    }
}
