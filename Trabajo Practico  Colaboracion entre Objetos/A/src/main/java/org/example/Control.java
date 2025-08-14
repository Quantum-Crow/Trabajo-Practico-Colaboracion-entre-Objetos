package org.example;

public class Control {
    private int id; //bruh x3
    private String denominacion;
    private boolean esObligatorio;

    public Control(int id, String denominacion, boolean esObligatorio) {
        this.id = id;
        this.denominacion = denominacion;
        this.esObligatorio = esObligatorio;
    }

    public String getDenominacion() {
        return denominacion;
    }

    public boolean isEsObligatorio() {
        return esObligatorio;
    }
}
