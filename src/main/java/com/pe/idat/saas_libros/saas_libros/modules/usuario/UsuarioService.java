package com.pe.idat.saas_libros.saas_libros.modules.usuario;

import com.pe.idat.saas_libros.saas_libros.modules.persona.PersonaService;
import com.pe.idat.saas_libros.saas_libros.modules.usuario.dto.EditarUsuarioRequest;
import com.pe.idat.saas_libros.saas_libros.modules.usuario.dto.UsuarioResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PersonaService personaService;

    public UsuarioService(UsuarioRepository usuarioRepository, PersonaService personaService) {
        this.usuarioRepository = usuarioRepository;
        this.personaService = personaService;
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

        usuario.getBiblioteca().setNombre(request.nombreBiblioteca());
        usuario.getPersona().setEmail(request.email());
        usuario.setContrasenia(request.contrasenia());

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
