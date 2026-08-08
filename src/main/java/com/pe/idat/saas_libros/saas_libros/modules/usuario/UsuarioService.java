package com.pe.idat.saas_libros.saas_libros.modules.usuario;

import com.pe.idat.saas_libros.saas_libros.modules.usuario.dto.EditarUsuarioRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> obtenerUsuarios() {
        return usuarioRepository.findAll();
    }

    public Usuario obtenerUsuarioPorID(Long usuarioID) {
        return usuarioRepository.findById(usuarioID)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado."));
    }

    public boolean editarUsuario(Long usuarioID, EditarUsuarioRequest request) {
        Usuario usuario = obtenerUsuarioPorID(usuarioID);

        usuario.getBiblioteca().setNombre(request.nombreBiblioteca());
        usuario.getPersona().setEmail(request.email());
        usuario.getPersona().setTelefono(request.telefono());
        usuario.setContrasenia(request.contrasenia());

        usuarioRepository.save(usuario);
        return true;
    }

    public boolean eliminarUsuario(Long usuarioID) {
        if (!usuarioRepository.existsById(usuarioID)) return false;
        usuarioRepository.deleteById(usuarioID);
        return true;
    }
}
