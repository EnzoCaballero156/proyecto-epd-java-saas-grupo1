package com.pe.idat.saas_libros.saas_libros.entity;

import java.util.ArrayList;
import java.util.List;

public class User {
    private Long id;
    private String nombre;
    private String email;
    private String password;
    private String pais;
    private String telefono;
    private List<Libro> catalogo = new ArrayList<>();

    public User() {

    }

    public User(Long id, String nombre, String email, String password, String pais, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.password = password;
        this.pais = pais;
        this.telefono = telefono;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public List<Libro> getCatalogo() {
        return catalogo;
    }
}
