package org.example;
import java.util.ArrayList;
import java.util.List;

public class Vivienda {
    private long id;
    private String calle;
    private int numeroCalle;
    private double superficieTerreno;
    private Barrio barrio;
    private List<Habitacion> habitaciones;

    public Vivienda(long id, String calle, int numeroCalle, double superficieTerreno) {
        this.id = id;
        this.calle = calle;
        this.numeroCalle = numeroCalle;
        this.superficieTerreno = superficieTerreno;
        this.habitaciones = new ArrayList<>();
    }

    public void setBarrio(Barrio barrio) {
        this.barrio = barrio;
    }

    public void agregarHabitacion(Habitacion habitacion) {
        habitaciones.add(habitacion);
        habitacion.setVivienda(this);
    }

    public double getMetrosCuadradosCubiertos() {
        double total = 0;
        for (Habitacion h : habitaciones) {
            total += h.getMetrosCuadrados();
        }
        if (total > superficieTerreno) {
            throw new RuntimeException("La superficie cubierta no puede ser mayor a la superficie del terreno");
        }
        return total;
    }

    public double getSuperficieTerreno() {
        return superficieTerreno;
    }

    public List<Habitacion> getHabitaciones() {
        return habitaciones;
    }
}
