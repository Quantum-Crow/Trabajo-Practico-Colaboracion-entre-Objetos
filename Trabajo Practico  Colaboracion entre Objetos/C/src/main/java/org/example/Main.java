package org.example;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        TipoActividad ta1 = new TipoActividad(1, "Capacitación", 10.5);
        TipoActividad ta2 = new TipoActividad(2, "ඞ ඞ ඞ", 20.0);

        Sector s1 = new Sector(1, "Administración", "Oficina");
        Sector s2 = new Sector(2, "Recursos Humanos", "Oficina");
        s1.agregarSubSector(s2);

        Persona p1 = new Persona("Homero Simpson", "DNI", 12345678, 123456, "Homero@mail.com", "1122334455");
        p1.setSector(s1);

        p1.agregarActividad(new Actividad(LocalDate.of(2024, 5, 1), LocalDate.of(2024, 5, 5), "Curso Java", "Programación avanzada", ta1));
        p1.agregarActividad(new Actividad(LocalDate.of(2024, 6, 1), LocalDate.of(2024, 6, 10), "Proyecto Web", "Desarrollo página", ta2));
        p1.agregarActividad(new Actividad(LocalDate.of(2025, 5, 1), LocalDate.of(2025, 5, 5), "Capacitación Liderazgo", "Gestión de equipos", ta1));

        System.out.println("Total puntos asignados: " + p1.totalPuntosAsignados());
        System.out.println("Total puntos asignados tipo 1: " + p1.totalPuntosAsignados(1));
        System.out.println("Total puntos asignados tipo 1 en 2024: " + p1.totalPuntosAsignados(1, 2024));

        System.out.println("Subsectores de s1: " + s1.obtenerTotalSubsectores().size());
    }
}
