package com.pe.idat.saas_libros.saas_libros.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "UBICACION")
public class Ubicacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "DISTRITO_ID")
    @JsonBackReference
    private Distrito distrito;

    @Column(name = "REFERENCIAS", nullable = false, unique = true)
    private String referencias;

    @OneToMany(mappedBy = "ubicacion", cascade = CascadeType.ALL)
    private List<Persona> personas = new ArrayList<>();

    public Ubicacion(Distrito distrito, String referencias) {
        this.distrito = distrito;
        this.referencias = referencias;
    }

    public Distrito getDistrito() {
        return distrito;
    }

    public void setDistrito(Distrito distrito) {
        this.distrito = distrito;
    }

    public String getReferencias() {
        return referencias;
    }

    public void setReferencias(String referencias) {
        this.referencias = referencias;
    }

    public List<Persona> getPersonas() {
        return personas;
    }
}
