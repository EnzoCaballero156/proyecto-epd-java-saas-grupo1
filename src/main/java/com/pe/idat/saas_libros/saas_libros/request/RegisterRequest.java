package com.pe.idat.saas_libros.saas_libros.request;

public class RegisterRequest {
    private String nombreUsuario;
    private String telefonoUsuario;
    private String dni;
    private String nombreBiblioteca;
    private String razonSocial;
    private String telefonoBiblioteca;
    private Long paisID;
    private String departamento;
    private String distrito;
    private String referencias;
    private String email;
    private String contrasenia;

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getTelefonoUsuario() {
        return telefonoUsuario;
    }

    public void setTelefonoUsuario(String telefonoUsuario) {
        this.telefonoUsuario = telefonoUsuario;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombreBiblioteca() {
        return nombreBiblioteca;
    }

    public void setNombreBiblioteca(String nombreBiblioteca) {
        this.nombreBiblioteca = nombreBiblioteca;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getTelefonoBiblioteca() {
        return telefonoBiblioteca;
    }

    public void setTelefonoBiblioteca(String telefonoBiblioteca) {
        this.telefonoBiblioteca = telefonoBiblioteca;
    }

    public Long getPaisID() {
        return paisID;
    }

    public void setPaisID(Long paisID) {
        this.paisID = paisID;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }
}
