package com.pe.idat.saas_libros.saas_libros.dto;

public class EditarLibroDTO {
    private String titulo;
    private String descripcion;
    private String autor;
    private String genero;
    private String año;
    private Double precio;
    private Integer stock;

    public EditarLibroDTO(Integer stock, Double precio, String año, String genero, String autor, String descripcion, String titulo) {
        this.stock = stock;
        this.precio = precio;
        this.año = año;
        this.genero = genero;
        this.autor = autor;
        this.descripcion = descripcion;
        this.titulo = titulo;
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
        this.stock = stock;
    }
}
