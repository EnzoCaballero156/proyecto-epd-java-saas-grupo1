package com.pe.idat.saas_libros.saas_libros.modules.biblioteca_libro;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.pe.idat.saas_libros.saas_libros.modules.biblioteca.Biblioteca;
import com.pe.idat.saas_libros.saas_libros.modules.libro.Libro;
import jakarta.persistence.*;

@Entity
@Table(name = "BIBLIOTECA_LIBRO")
public class BibliotecaLibro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "BIBLIOTECA_ID")
    @JsonBackReference
    private Biblioteca biblioteca;

    @ManyToOne
    @JoinColumn(name = "LIBRO_ID")
    @JsonBackReference
    private Libro libro;

    @Column(name = "STOCK", nullable = false)
    private Integer stock;

    public BibliotecaLibro() {}

    public BibliotecaLibro(Biblioteca biblioteca, Libro libro, Integer stock) {
        this.biblioteca = biblioteca;
        this.libro = libro;
        this.stock = stock;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Biblioteca getBiblioteca() {
        return biblioteca;
    }

    public void setBiblioteca(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}
