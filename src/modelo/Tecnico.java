package modelo;

import java.util.List;

public class Tecnico extends Empleado {
    private List<String> cualificaciones;

    public Tecnico(String nif, String nombre, String apellidos, String puesto, double salarioBase, List<String> cualificaciones) {
        super(nif, nombre, apellidos, puesto, salarioBase);
        this.cualificaciones = cualificaciones;
    }

    @Override
    public double calcularSalarioMensual() {
        return nomina.calcularSalarioNeto();
    }

    @Override
    public String toString() {
        return super.toString() + " - Cualificaciones: " + cualificaciones;
    }
}
