package com.practica.svc_prestamos.domain.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Prestamo implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;

    private String isbn;

    private String miembroId;

    private LocalDate fechaPrestamo;

    private LocalDate fechaDevolucion;

    private String estado;

    public Prestamo() {
    }

    public Prestamo(
            Long id,
            String isbn,
            String miembroId,
            LocalDate fechaPrestamo,
            LocalDate fechaDevolucion,
            String estado
    ) {

        this.id = id;

        this.isbn = isbn;

        this.miembroId = miembroId;

        this.fechaPrestamo = fechaPrestamo;

        this.fechaDevolucion = fechaDevolucion;

        this.estado = estado;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getMiembroId() {
        return miembroId;
    }

    public void setMiembroId(String miembroId) {
        this.miembroId = miembroId;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
