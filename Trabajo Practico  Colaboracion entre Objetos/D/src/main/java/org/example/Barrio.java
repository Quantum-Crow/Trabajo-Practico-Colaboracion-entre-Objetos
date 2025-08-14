package org.example;

import java.util.ArrayList;
import java.util.List;

public class Barrio {
    private long id;
    private String nombre;
    private String empresaConstructora;
    private List<Vivienda> viviendas;

    public Barrio(long id, String nombre, String empresaConstructora) {
        this.id = id;
        this.nombre = nombre;
        this.empresaConstructora = empresaConstructora;
        this.viviendas = new ArrayList<>();
    }

    public void agregarVivienda(Vivienda vivienda) {
        viviendas.add(vivienda);
        vivienda.setBarrio(this);
    }

    public double getSuperficieTotalTerreno() {
        double total = 0;
        for (Vivienda v : viviendas) {
            total += v.getSuperficieTerreno();
        }
        return total;
    }

    public double getSuperficieTotalCubierta() {
        double total = 0;
        for (Vivienda v : viviendas) {
            total += v.getMetrosCuadradosCubiertos();
        }
        return total;
    }

    public List<Vivienda> getViviendas() {
        return viviendas;
    }
}
