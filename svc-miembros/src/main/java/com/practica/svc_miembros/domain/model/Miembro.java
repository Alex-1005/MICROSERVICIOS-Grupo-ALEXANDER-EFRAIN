package com.practica.svc_miembros.domain.model;

import java.io.Serializable;

public class Miembro implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private String nombre;

    private String apellido;

    private String email;

    private String telefono;

    private Boolean activo;

    public Miembro() {
    }

    public Miembro(
            Long id,
            String nombre,
            String apellido,
            String email,
            String telefono,
            Boolean activo
    ) {

        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono = telefono;
        this.activo = activo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
}
