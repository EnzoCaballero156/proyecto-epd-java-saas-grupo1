package com.pe.idat.saas_libros.saas_libros.request;

import java.util.ArrayList;
import java.util.List;

public class RegistrarLibroRequest {
    private Long bibliotecaID;
    private Long autorID;
    private String titulo;
    private List<Long> generos = new ArrayList<>();
    private String anio;
    private Double precio;
    private Integer stock;

    public Long getBibliotecaID() {
        return bibliotecaID;
    }

    public void setBibliotecaID(Long bibliotecaID) {
        this.bibliotecaID = bibliotecaID;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Long getAutorID() {
        return autorID;
    }

    public void setAutorID(Long autorID) {
        this.autorID = autorID;
    }

    public List<Long> getGeneros() {
        return generos;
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

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}
