package com.pe.idat.saas_libros.saas_libros.entity;

public class Libro {
    private Long id;
    private Long usuarioID;
    private String titulo;
    private String descripcion;
    private String autor;
    private String genero;
    private String año;
    private Double precio;
    private Integer stock;

    public Libro(Integer stock, Double precio, String año, String genero, String autor, String descripcion, String titulo, Long usuarioID, Long id) {
        this.stock = stock;
        this.precio = precio;
        this.año = año;
        this.genero = genero;
        this.autor = autor;
        this.descripcion = descripcion;
        this.titulo = titulo;
        this.usuarioID = usuarioID;
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public Long getUsuarioID() {
        return usuarioID;
    }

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
