package com.pe.idat.saas_libros.saas_libros.request;

public class ActualizarStockRequest {
    private Long bibliotecaID;
    private Integer stock;

    public ActualizarStockRequest(Integer stock, Long bibliotecaID) {
        this.bibliotecaID = bibliotecaID;
        this.stock = stock;
    }

    public Long getBibliotecaID() {
        return bibliotecaID;
    }

    public void setBibliotecaID(Long bibliotecaID) {
        this.bibliotecaID = bibliotecaID;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}
