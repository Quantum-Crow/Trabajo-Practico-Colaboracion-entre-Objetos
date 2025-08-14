package org.example;
import java.util.ArrayList;
import java.util.List;

public class Persona {
    private String nombre;
    private String tipoDocumento;
    private long nroDocumento;
    private int telefono;
    private String email;
    private String celular;
    private Sector sector;
    private List<Actividad> actividades;

    public Persona(String nombre, String tipoDocumento, long nroDocumento, int telefono, String email, String celular) {
        this.nombre = nombre;
        this.tipoDocumento = tipoDocumento;
        this.nroDocumento = nroDocumento;
        this.telefono = telefono;
        this.email = email;
        this.celular = celular;
        this.actividades = new ArrayList<>();
    }

    public void setSector(Sector sector) {
        if (this.sector != null) {
            this.sector.getPersonas().remove(this);
        }
        this.sector = sector;
        if (sector != null && !sector.getPersonas().contains(this)) {
            sector.getPersonas().add(this);
        }
    }

    public void agregarActividad(Actividad actividad) {
        if (!actividades.contains(actividad)) {
            actividades.add(actividad);
            actividad.setPersona(this);
        }
    }

    public double totalPuntosAsignados() {
        return actividades.stream()
                .mapToDouble(a -> a.getTipoActividad().getPuntosAsignados())
                .sum();
    }

    public double totalPuntosAsignados(int codigo) {
        return actividades.stream()
                .filter(a -> a.getTipoActividad().getCodigo() == codigo)
                .mapToDouble(a -> a.getTipoActividad().getPuntosAsignados())
                .sum();
    }

    public double totalPuntosAsignados(int codigo, int anio) {
        return actividades.stream()
                .filter(a -> a.getTipoActividad().getCodigo() == codigo
                        && a.getFechaInicio().getYear() == anio)
                .mapToDouble(a -> a.getTipoActividad().getPuntosAsignados())
                .sum();
    }

    public List<Actividad> getActividades() {
        return actividades;
    }
}
