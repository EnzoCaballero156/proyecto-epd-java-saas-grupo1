package com.pe.idat.saas_libros.saas_libros.service;

import com.pe.idat.saas_libros.saas_libros.dto.EditarUsuarioDTO;
import com.pe.idat.saas_libros.saas_libros.dto.LoginDTO;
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

    public User autenticar(LoginDTO dto) {

        User user = userRepository.findByEmail(dto.getEmail()).orElse(null);

        if(user == null){
            return null;
        }

        if(user.getPassword().equals(dto.getPassword())
                && user.getPais().equals(dto.getPais())){
            return user;
        }

        return null;
    }

    public User editarUsuario(Long id, EditarUsuarioDTO dto) {

        User usuario = userRepository.findById(id).orElse(null);

        if(usuario == null){
            return null;
        }

        usuario.setNombre(dto.getNombre());
        usuario.setEmail(dto.getEmail());
        usuario.setPassword(dto.getPassword());
        usuario.setPais(dto.getPais());
        usuario.setTelefono(dto.getTelefono());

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
