package com.pe.idat.saas_libros.saas_libros.modules.biblioteca;

import com.pe.idat.saas_libros.saas_libros.modules.biblioteca_libro.BibliotecaLibro;
import com.pe.idat.saas_libros.saas_libros.modules.usuario.Usuario;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "BIBLIOTECA")
public class Biblioteca {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "NOMBRE", nullable = false, length = 150)
    private String nombre;

    @Column(name = "RAZON_SOCIAL", nullable = false, length = 150)
    private String razonSocial;

    @Column(name = "TELEFONO", nullable = false, length = 15)
    private String telefono;

    @OneToOne(mappedBy = "biblioteca", cascade = CascadeType.ALL, orphanRemoval = true)
    private Usuario usuario;

    @OneToMany(mappedBy = "biblioteca", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BibliotecaLibro> libros = new ArrayList<>();

    public Biblioteca() {

    }

    public Biblioteca(String nombre, String razonSocial, String telefono) {
        this.nombre = nombre;
        this.razonSocial = razonSocial;
        this.telefono = telefono;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
