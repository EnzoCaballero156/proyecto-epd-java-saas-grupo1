package com.pe.idat.saas_libros.saas_libros.service;

import com.pe.idat.saas_libros.saas_libros.request.EditarUsuarioRequest;
import com.pe.idat.saas_libros.saas_libros.entity.Usuario;
import com.pe.idat.saas_libros.saas_libros.repository.UsuarioRepository;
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

    public Usuario obtenerUsuarioPorID(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado."));
    }

    public boolean editarUsuario(Long id, EditarUsuarioRequest request) {
        Usuario usuario = obtenerUsuarioPorID(id);

        usuario.getBiblioteca().setNombre(request.getNombreBiblioteca());
        usuario.getPersona().setEmail(request.getEmail());
        usuario.getPersona().setTelefono(request.getTelefono());
        usuario.setContrasenia(request.getPassword());

        usuarioRepository.save(usuario);
        return true;
    }

    public boolean eliminarUsuario(Long id) {
        if (!usuarioRepository.existsById(id)) return false;
        usuarioRepository.deleteById(id);
        return true;
    }
}
