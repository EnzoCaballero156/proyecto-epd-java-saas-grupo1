package com.pe.idat.saas_libros.saas_libros.service;

import com.pe.idat.saas_libros.saas_libros.request.EditarUsuarioRequest;
import com.pe.idat.saas_libros.saas_libros.request.LoginRequest;
import com.pe.idat.saas_libros.saas_libros.entity.User;
import com.pe.idat.saas_libros.saas_libros.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> obtenerUsuarios() {
        return userRepository.findAll();
    }

    public User obtenerUsuarioPorID(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public User registrarUsuario(User user) {
        return userRepository.save(user);
    }

    public User autenticar(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail()).orElse(null);

        if(user == null){
            return null;
        }

        if(user.getPassword().equals(request.getPassword())
                && user.getPais().equals(request.getPais())){
            return user;
        }

        return null;
    }

    public User editarUsuario(Long id, EditarUsuarioRequest request) {

        User usuario = userRepository.findById(id).orElse(null);

        if(usuario == null){
            return null;
        }

        usuario.setNombre(request.getNombre());
        usuario.setEmail(request.getEmail());
        usuario.setPassword(request.getPassword());
        usuario.setPais(request.getPais());
        usuario.setTelefono(request.getTelefono());

        return userRepository.save(usuario);

    }

    public boolean eliminarUsuario(Long id){
        if(!userRepository.existsById(id)){
            return false;
        }

        userRepository.deleteById(id);
        return true;
    }

}
