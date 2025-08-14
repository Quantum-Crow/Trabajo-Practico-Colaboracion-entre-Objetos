package org.example;
public class Main {
    public static void main(String[] args) {
        Barrio barrio = new Barrio(1, "San Martin", "Constructora SA");

        Vivienda v1 = new Vivienda(1, "Av. Siempre Viva", 742, 120);
        Vivienda v2 = new Vivienda(2, "Calle Falsa", 123, 80);

        barrio.agregarVivienda(v1);
        barrio.agregarVivienda(v2);

        Habitacion h1 = new Habitacion(1, "Dormitorio", 20);
        Habitacion h2 = new Habitacion(2, "Cocina", 15);
        Habitacion h3 = new Habitacion(3, "Living", 25);
        Habitacion h4 = new Habitacion(4, "Dormitorio", 30);
        Habitacion h5 = new Habitacion(5, "Baño", 10);

        v1.agregarHabitacion(h1);
        v1.agregarHabitacion(h2);
        v1.agregarHabitacion(h3);
        v2.agregarHabitacion(h4);
        v2.agregarHabitacion(h5);

        System.out.println("Superficie total terreno del barrio: " + barrio.getSuperficieTotalTerreno());
        System.out.println("Metros cubiertos de vivienda 1: " + v1.getMetrosCuadradosCubiertos());
        System.out.println("Metros cubiertos de vivienda ඞ: " + v2.getMetrosCuadradosCubiertos());
        System.out.println("Superficie total cubierta del barrio: " + barrio.getSuperficieTotalCubierta());
    }
}
