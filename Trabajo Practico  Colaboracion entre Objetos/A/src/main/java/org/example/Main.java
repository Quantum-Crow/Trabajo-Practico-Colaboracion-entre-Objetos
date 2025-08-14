package org.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        Control c1 = new Control(1, "Verificación Documental", true);
        Control c2 = new Control(2, "Inspección Física", true);
        Control c3 = new Control(3, "Control Administrativo", false);

        EstadoControl e1 = new EstadoControl(1, true);
        EstadoControl e2 = new EstadoControl(2, true);
        EstadoControl e3 = new EstadoControl(3, false);

        Expediente exp1 = new Expediente(1, "A", 101, "Permiso Construcción", "Obra", "Urbano");
        Expediente exp2 = new Expediente(2, "B", 102, "Permiso Comercial", "Licencia", "Comercial");
        Expediente exp3 = new Expediente(3, "ඞ", 103, "Habilitación Evento", "Evento", "Cultural");

        exp1.agregarControl(c1, e1);
        exp1.agregarControl(c2, e2);
        exp1.agregarControl(c3, e3);

        exp2.agregarControl(c1, e1);
        exp2.agregarControl(c2, e3);

        exp3.agregarControl(c1, e1);

        exp1.agregarExpedienteAsociado(exp2);
        exp2.agregarExpedienteAsociado(exp3);

        System.out.println("A.1 Carátula: " + exp1.getCaratulaExpediente());
        System.out.println("A.2 Controles obligatorios: " + exp1.getControlesObligatorios());
        System.out.println("A.3 Todos obligatorios aprobados (exp1): " + exp1.getEstadoControles());
        System.out.println("A.3 Todos obligatorios aprobados (exp2): " + exp2.getEstadoControles());

        List<Expediente> listaExpedientes = exp1.listaExpedientes();
        System.out.println("A.4 Lista recursiva de expedientes asociados a exp1: " + listaExpedientes);
    }
}
