package com.pe.idat.saas_libros.saas_libros.service;

import com.pe.idat.saas_libros.saas_libros.request.EditarUsuarioRequest;
import com.pe.idat.saas_libros.saas_libros.request.LoginRequest;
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
        return usuarioRepository.findById(id).orElse(null);
    }

    public Usuario registrarUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public Usuario autenticar(LoginRequest request) {

//        Usuario usuario = usuarioRepository.findByEmail(request.getEmail()).orElse(null);
//
//        if(usuario == null){
//            return null;
//        }
//
//        if(usuario.getPassword().equals(request.getPassword())
//                && usuario.getPais().equals(request.getPais())){
//            return usuario;
//        }

        return null;
    }

    public boolean editarUsuario(Long id, EditarUsuarioRequest request) {

//        Usuario usuario = usuarioRepository.findById(id).orElse(null);
//
//        if(usuario == null){
//            return null;
//        }
//
//        usuario.setNombre(request.getNombre());
//        usuario.setEmail(request.getEmail());
//        usuario.setContrasenia(request.getPassword());
//        usuario.setPais(request.getPais());
//        usuario.setTelefono(request.getTelefono());

//        return usuarioRepository.save(usuario);

        return true;

    }

    public boolean eliminarUsuario(Long id){
        if(!usuarioRepository.existsById(id)){
            return false;
        }

        usuarioRepository.deleteById(id);
        return true;
    }

}
