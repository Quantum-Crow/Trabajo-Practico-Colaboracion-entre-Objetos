package org.example;

import java.util.ArrayList;
import java.util.List;

public class Sector {
    private int numero;
    private String denominacion;
    private String tipo;
    private List<Sector> subSectores;
    private List<Persona> personas;

    public Sector(int numero, String denominacion, String tipo) {
        this.numero = numero;
        this.denominacion = denominacion;
        this.tipo = tipo;
        this.subSectores = new ArrayList<>();
        this.personas = new ArrayList<>();
    }

    public void agregarSubSector(Sector sector) {
        if (!subSectores.contains(sector)) {
            subSectores.add(sector);
        }
    }

    public List<Persona> getPersonas() {
        return personas;
    }

    public List<Sector> getSubSectores() {
        return subSectores;
    }

    public List<Sector> obtenerTotalSubsectores() {
        List<Sector> total = new ArrayList<>(subSectores);
        for (Sector s : subSectores) {
            total.addAll(s.obtenerTotalSubsectores());
        }
        return total;
    }
}
