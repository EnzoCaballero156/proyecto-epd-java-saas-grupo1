package com.pe.idat.saas_libros.saas_libros.modules.persona;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.pe.idat.saas_libros.saas_libros.modules.ubicacion.Ubicacion;
import com.pe.idat.saas_libros.saas_libros.modules.usuario.Usuario;
import jakarta.persistence.*;

@Entity
@Table(name = "PERSONA")
public class Persona {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "UBICACION_ID")
    @JsonBackReference
    private Ubicacion ubicacion;

    @Column(name = "EMAIL", nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "NOMBRE", nullable = false, length = 150)
    private String nombre;

    @Column(name = "TELEFONO", nullable = false, length = 20)
    private String telefono;

    @Column(name = "DNI", nullable = false, length = 15)
    private String dni;

    @OneToOne(mappedBy = "persona", cascade = CascadeType.ALL, orphanRemoval = true)
    private Usuario usuario;

    public Persona() {

    }

    public Persona(Ubicacion ubicacion, String email, String nombre, String telefono, String dni) {
        this.ubicacion = ubicacion;
        this.email = email;
        this.nombre = nombre;
        this.telefono = telefono;
        this.dni = dni;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Ubicacion getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(Ubicacion ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
