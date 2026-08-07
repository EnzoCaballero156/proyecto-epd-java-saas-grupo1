package com.pe.idat.saas_libros.saas_libros.modules.ubicacion;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.pe.idat.saas_libros.saas_libros.modules.pais.Pais;
import com.pe.idat.saas_libros.saas_libros.modules.persona.Persona;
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
    @JoinColumn(name = "PAIS_ID")
    @JsonBackReference
    private Pais pais;

    @Column(name = "DEPARTAMENTO", nullable = false, length = 200)
    private String departamento;

    @Column(name = "DISTRITO", nullable = false, length = 200)
    private String distrito;

    @Column(name = "REFERENCIAS", nullable = false, unique = true)
    private String referencias;

    @OneToMany(mappedBy = "ubicacion", cascade = CascadeType.ALL)
    private List<Persona> personas = new ArrayList<>();

    public Ubicacion() {

    }

    public Ubicacion(Pais pais, String departamento, String distrito, String referencias) {
        this.pais = pais;
        this.departamento = departamento;
        this.distrito = distrito;
        this.referencias = referencias;
    }

    public Pais getPais() {
        return pais;
    }

    public void setPais(Pais pais) {
        this.pais = pais;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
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
