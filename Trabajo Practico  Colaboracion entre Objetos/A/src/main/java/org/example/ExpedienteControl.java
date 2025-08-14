package org.example;

public class ExpedienteControl {
    private Expediente expediente; //bruh x4
    private Control control;
    private EstadoControl estadoControl;

    public ExpedienteControl(Expediente expediente, Control control, EstadoControl estadoControl) {
        this.expediente = expediente;
        this.control = control;
        this.estadoControl = estadoControl;
    }

    public Control getControl() {
        return control;
    }

    public EstadoControl getEstadoControl() {
        return estadoControl;
    }
}
