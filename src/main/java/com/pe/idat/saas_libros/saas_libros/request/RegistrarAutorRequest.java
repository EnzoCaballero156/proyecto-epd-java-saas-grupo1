package com.pe.idat.saas_libros.saas_libros.request;

public class RegistrarAutorRequest {
    private Long paisID;
    private String nombre;
    private String apellido;
    private String fechaNacimiento;

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Long getPaisID() {
        return paisID;
    }

    public void setPaisID(Long paisID) {
        this.paisID = paisID;
    }
}
