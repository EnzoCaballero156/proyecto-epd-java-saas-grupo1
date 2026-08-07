package com.pe.idat.saas_libros.saas_libros.modules.libro;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.pe.idat.saas_libros.saas_libros.modules.autor.Autor;
import com.pe.idat.saas_libros.saas_libros.modules.biblioteca_libro.BibliotecaLibro;
import com.pe.idat.saas_libros.saas_libros.modules.genero.Genero;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "LIBRO")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "AUTOR_ID")
    @JsonBackReference
    private Autor autor;

    @Column(name = "ANIO", length = 4)
    private String anio;

    @Column(name = "PRECIO")
    private Double precio;

    @Column(name = "TITULO", nullable = false, length = 150)
    private String titulo;

    @OneToMany(mappedBy = "libro", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BibliotecaLibro> bibliotecas = new ArrayList<>();

    @ManyToMany
    @JoinTable(
            joinColumns = @JoinColumn(name = "LIBRO_ID"),
            inverseJoinColumns = @JoinColumn(name = "GENERO_ID")
    )
    private List<Genero> generos = new ArrayList<>();

    public Libro() {}

    public Libro(Autor autor, String anio, Double precio, String titulo) {
        this.autor = autor;
        this.anio = anio;
        this.precio = precio;
        this.titulo = titulo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public String getAnio() {
        return anio;
    }

    public void setAnio(String anio) {
        this.anio = anio;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public List<BibliotecaLibro> getBibliotecas() {
        return bibliotecas;
    }

    public List<Genero> getGeneros() {
        return generos;
    }
}
