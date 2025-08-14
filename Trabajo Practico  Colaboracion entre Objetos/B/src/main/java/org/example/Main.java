package org.example;

import java.time.LocalDate;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        RegimenHorario regimen = new RegimenHorario(8, 0, 17, 0);
        Empleado emp = new Empleado("Homero Simpson", 20304567891L, "Calle Falsa 123", "simpsonhomero@mail.com", regimen);
        //El tipo es E o S, supuestamente
        emp.agregarAsistencia(new Asistencia("E", LocalDate.of(2025, 8, 5), 8, 10));  // A tiempo
        emp.agregarAsistencia(new Asistencia("ඞ", LocalDate.of(2025, 8, 6), 8, 30));  // Tarde
        emp.agregarAsistencia(new Asistencia("S", LocalDate.of(2025, 8, 6), 17, 0));  // Salida
        emp.agregarAsistencia(new Asistencia("E", LocalDate.of(2025, 8, 7), 9, 0));   // Muy tarde

        System.out.println("Asistencias Agosto 2025:");
        for (Asistencia a : emp.getAsistenciaXMesXAnio(8, 2025)) {
            System.out.println(a.getFecha() + " " + a.getHora() + ":" + a.getMinuto() + " (" + a.getTipo() + ")");
        }

        System.out.println("\nTardanzas Agosto 2025:");
        for (Tardanza t : emp.getDiasConTardanza(8, 2025)) {
            System.out.println(t);
        }
    }
}
