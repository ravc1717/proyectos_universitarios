package com.trips.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Rol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombreRol;
    private String descripcionRol;
    private Boolean estadoRol;
    private LocalDate fechaCreacion;

    public Rol() {}

    public Rol(String nombreRol, String descripcionRol, Boolean estadoRol, LocalDate fechaCreacion) {
        this.nombreRol = nombreRol;
        this.descripcionRol = descripcionRol;
        this.estadoRol = estadoRol;
        this.fechaCreacion = fechaCreacion;
    }

    public Long getId() { return id; }

    public String getNombreRol() { return nombreRol; }
    public void setNombreRol(String nombreRol) { this.nombreRol = nombreRol; }

    public String getDescripcionRol() { return descripcionRol; }
    public void setDescripcionRol(String descripcionRol) { this.descripcionRol = descripcionRol; }

    public Boolean getEstadoRol() { return estadoRol; }
    public void setEstadoRol(Boolean estadoRol) { this.estadoRol = estadoRol; }

    public LocalDate getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDate fechaCreacion) { this.fechaCreacion = fechaCreacion; }
}