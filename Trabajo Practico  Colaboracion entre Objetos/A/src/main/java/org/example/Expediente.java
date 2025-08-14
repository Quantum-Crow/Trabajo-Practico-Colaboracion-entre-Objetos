package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Expediente {
    private int id;
    private String letra;
    private int numero;
    private String descripcion;
    private String tipo; //Bruh
    private String ambito; //Bruh x2

    private List<ExpedienteControl> controlesAsociados = new ArrayList<>();

    private List<Expediente> expedientesAsociados = new ArrayList<>();

    public Expediente(int id, String letra, int numero, String descripcion, String tipo, String ambito) { //constructos basico, para una programa basico
        this.id = id;
        this.letra = letra;
        this.numero = numero;
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.ambito = ambito;
    }

    public void agregarControl(Control control, EstadoControl estado) {
        controlesAsociados.add(new ExpedienteControl(this, control, estado));
    }

    public void agregarExpedienteAsociado(Expediente exp) {
        expedientesAsociados.add(exp);
    }

    // A.1
    public String getCaratulaExpediente() {
        return numero + "-" + letra + "-" + descripcion;
    }

    // A.2
    public String getControlesObligatorios() {
        return controlesAsociados.stream()
                .filter(ec -> ec.getControl().isEsObligatorio())
                .map(ec -> ec.getControl().getDenominacion())
                .collect(Collectors.joining(", "));
    }

    // A.3
    public boolean getEstadoControles() {
        return controlesAsociados.stream()
                .filter(ec -> ec.getControl().isEsObligatorio())
                .allMatch(ec -> ec.getEstadoControl().isAprobado());
    }

    // A.4
    public List<Expediente> listaExpedientes() {
        List<Expediente> lista = new ArrayList<>();
        agregarExpedientesRecursivo(this, lista);
        return lista;
    }

    private void agregarExpedientesRecursivo(Expediente exp, List<Expediente> acumulador) {
        for (Expediente hijo : exp.expedientesAsociados) {
            acumulador.add(hijo);
            agregarExpedientesRecursivo(hijo, acumulador);
        }
    }

    //no getter, no setters, solo klavkalash

    @Override
    public String toString() {
        return getCaratulaExpediente();
    }
}
