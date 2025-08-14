package org.example;
public class Habitacion {
    private long id;
    private String nombre;
    private long metrosCuadrados;
    private Vivienda vivienda;

    public Habitacion(long id, String nombre, long metrosCuadrados) {
        this.id = id;
        this.nombre = nombre;
        this.metrosCuadrados = metrosCuadrados;
    }

    public void setVivienda(Vivienda vivienda) {
        this.vivienda = vivienda;
    }

    public long getMetrosCuadrados() {
        return metrosCuadrados;
    }
}
