package org.example;

import java.time.LocalDate;

public class Asistencia {
    private long id;
    private String tipo; // E o S
    private LocalDate fecha;
    private int hora;
    private int minuto;
    private Empleado empleado;

    public Asistencia(String tipo, LocalDate fecha, int hora, int minuto) {
        this.tipo = tipo;
        this.fecha = fecha;
        this.hora = hora;
        this.minuto = minuto;
    }

    public String getTipo() { return tipo; }
    public LocalDate getFecha() { return fecha; }
    public int getHora() { return hora; }
    public int getMinuto() { return minuto; }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }
}

