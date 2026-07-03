package com.pe.idat.saas_libros.saas_libros.service;

import com.pe.idat.saas_libros.saas_libros.dto.EditarUsuarioDTO;
import com.pe.idat.saas_libros.saas_libros.dto.LoginDTO;
import com.pe.idat.saas_libros.saas_libros.entity.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private final List<User> listaUsuarios = new ArrayList<>();

    public UserService() {
        listaUsuarios.add(new User(1L, "Emp1", "emp1@hotmail.com", "abc123", "Perú", "15298351"));
        listaUsuarios.add(new User(2L, "Emp2", "emp2@gmail.com", "321cba", "Bolivia", "981092512"));
        listaUsuarios.add(new User(3L, "Emp3", "emp3@outlook.com", "231def", "Ecuador", "09824811"));
        listaUsuarios.add(new User(4L, "Emp4", "emp4@idat.pe", "401gfh", "México", "419825016"));
    }

    public List<User> obtenerUsuarios() {
        return listaUsuarios;
    }

    public User obtenerUsuarioPorID(Long id) {
        return listaUsuarios.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst().orElse(null);
    }

    public User registrarUsuario(User user) {
        listaUsuarios.add(user);
        return user;
    }

    public User autenticar(LoginDTO dto) {
        return listaUsuarios.stream()
                .filter(user -> user.getEmail().equals(dto.getEmail())
                        && user.getPassword().equals(dto.getPassword())
                        && user.getPais().equals(dto.getPais()))
                .findFirst().orElse(null);
    }

    public User editarUsuario(Long id, EditarUsuarioDTO dto) {
        User usuarioEncontrado = obtenerUsuarioPorID(id);
        if (usuarioEncontrado == null) return null;

        usuarioEncontrado.setNombre(dto.getNombre());
        usuarioEncontrado.setEmail(dto.getEmail());
        usuarioEncontrado.setPassword(dto.getPassword());
        usuarioEncontrado.setPais(dto.getPais());
        usuarioEncontrado.setTelefono(dto.getTelefono());

        return usuarioEncontrado;
    }

    public boolean eliminarUsuario(Long id) {
        User usuarioEncontrado = obtenerUsuarioPorID(id);
        if (usuarioEncontrado == null) return false;

        listaUsuarios.remove(usuarioEncontrado);
        return true;
    }
}
