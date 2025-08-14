package org.example;

import java.time.LocalDate;

public class Actividad {
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String nombre;
    private String descripcion;
    private TipoActividad tipoActividad;
    private Persona persona;

    public Actividad(LocalDate fechaInicio, LocalDate fechaFin, String nombre, String descripcion, TipoActividad tipoActividad) {
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.tipoActividad = tipoActividad;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public TipoActividad getTipoActividad() {
        return tipoActividad;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }
}
