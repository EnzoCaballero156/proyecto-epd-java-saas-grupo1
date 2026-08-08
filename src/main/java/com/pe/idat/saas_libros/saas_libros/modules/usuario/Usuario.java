package com.pe.idat.saas_libros.saas_libros.modules.usuario;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.pe.idat.saas_libros.saas_libros.modules.biblioteca.Biblioteca;
import com.pe.idat.saas_libros.saas_libros.modules.persona.Persona;
import jakarta.persistence.*;

@Entity
@Table(name = "USUARIO")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(cascade = CascadeType.REMOVE)
    @JoinColumn(name = "PERSONA_ID")
    @JsonBackReference
    private Persona persona;

    @OneToOne(cascade = CascadeType.REMOVE)
    @JoinColumn(name = "BIBLIOTECA_ID")
    @JsonBackReference
    private Biblioteca biblioteca;

    @Column(name = "CONTRASENIA", nullable = false, length = 100)
    private String contrasenia;

    public Usuario() {

    }

    public Usuario(Persona persona, Biblioteca biblioteca, String contrasenia) {
        this.persona = persona;
        this.biblioteca = biblioteca;
        this.contrasenia = contrasenia;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    public Biblioteca getBiblioteca() {
        return biblioteca;
    }

    public void setBiblioteca(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }
}
