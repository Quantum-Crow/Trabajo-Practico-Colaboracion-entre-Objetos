package org.example;

import java.time.LocalDate;

public class Tardanza {
    private long id;
    private String tipo; // E o S
    private LocalDate fecha;
    private int hora;
    private int minuto;
    private Empleado empleado;

    public Tardanza(String tipo, LocalDate fecha, int hora, int minuto) {
        this.tipo = tipo;
        this.fecha = fecha;
        this.hora = hora;
        this.minuto = minuto;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    @Override
    public String toString() {
        return "Tardanza: " + fecha + " Hora: " + hora + ":" + String.format("%02d", minuto);
    }
}
