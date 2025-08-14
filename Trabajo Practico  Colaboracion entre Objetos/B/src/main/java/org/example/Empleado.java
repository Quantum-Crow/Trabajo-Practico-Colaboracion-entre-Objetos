package org.example;

import java.util.ArrayList;
import java.util.List;

import java.util.ArrayList;
import java.util.List;

public class Empleado {
    private String nombre;
    private long cuit;
    private String domicilio;
    private String email;

    private RegimenHorario regimen;
    private List<Asistencia> asistencias = new ArrayList<>();
    private List<Tardanza> tardanzas = new ArrayList<>();

    public Empleado(String nombre, long cuit, String domicilio, String email, RegimenHorario regimen) {
        this.nombre = nombre;
        this.cuit = cuit;
        this.domicilio = domicilio;
        this.email = email;
        this.regimen = regimen;
    }

    public void agregarAsistencia(Asistencia asistencia) {
        asistencias.add(asistencia);
        asistencia.setEmpleado(this);
    }

    public List<Asistencia> getAsistenciaXMesXAnio(int mes, int anio) {
        List<Asistencia> filtradas = new ArrayList<>();
        for (Asistencia a : asistencias) {
            if (a.getFecha().getMonthValue() == mes && a.getFecha().getYear() == anio) {
                filtradas.add(a);
            }
        }
        return filtradas;
    }

    public List<Tardanza> getDiasConTardanza(int mes, int anio) {
        List<Asistencia> asistenciasFiltradas = getAsistenciaXMesXAnio(mes, anio);
        for (Asistencia a : asistenciasFiltradas) {
            if (a.getTipo().equalsIgnoreCase("E")) {
                int horaTotalAsistencia = a.getHora() * 60 + a.getMinuto();
                int horaTotalRegimen = regimen.getHoraIngreso() * 60 + regimen.getMinutoIngreso();

                if (horaTotalAsistencia > horaTotalRegimen + 15) {
                    Tardanza t = new Tardanza(
                            a.getTipo(),
                            a.getFecha(),
                            a.getHora(),
                            a.getMinuto()
                    );
                    t.setEmpleado(this);
                    tardanzas.add(t);
                }
            }
        }
        return tardanzas;
    }

    public String getNombre() { return nombre; }
    public long getCuit() { return cuit; }
}
