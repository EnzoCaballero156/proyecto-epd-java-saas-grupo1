package com.pe.idat.saas_libros.saas_libros.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "LIBRO")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "USUARIO_ID")
    @JsonBackReference
    private User usuario;

    @Column(name = "TITULO", nullable = false, length = 150)
    private String titulo;

    @Column(name = "DESCRIPCION", length = 500)
    private String descripcion;

    @Column(name = "AUTOR", nullable = false, length = 100)
    private String autor;

    @Column(name = "GENERO", length = 100)
    private String genero;

    @Column(name = "ANIO", length = 4)
    private String año;

    @Column(name = "PRECIO")
    private Double precio;

    @Column(name = "STOCK")
    private Integer stock;

    public Libro(){
    }

    public Libro(Integer stock, Double precio, String año, String genero, String autor, String descripcion, String titulo, User usuario) {
        this.stock = stock;
        this.precio = precio;
        this.año = año;
        this.genero = genero;
        this.autor = autor;
        this.descripcion = descripcion;
        this.titulo = titulo;
        this.usuario = usuario;
    }

    public Long getId() {
        return id;
    }

    public User getUsuario() {
        return usuario;
    }

    public void setUsuario(User usuario) { this.usuario = usuario; }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getAño() {
        return año;
    }

    public void setAño(String año) {
        this.año = año;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        if (stock == null) { this.stock = 0; return; }
        this.stock = stock;
    }
}
