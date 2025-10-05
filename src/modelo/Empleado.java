package modelo;

import java.io.Serializable;

public abstract class Empleado implements Serializable {
    protected String nif;
    protected String nombre;
    protected String apellidos;
    protected String puesto;
    protected Nomina nomina;

    public Empleado(String nif, String nombre, String apellidos, String puesto, double salarioBase) {
        this.nif = nif;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.puesto = puesto;
        this.nomina = new Nomina(salarioBase);
    }

    public abstract double calcularSalarioMensual();

    public String getNif() {
        return nif;
    }

    @Override
    public String toString() {
        return nombre + " " + apellidos + " (" + puesto + ") - NIF: " + nif + " - Neto mensual: " + calcularSalarioMensual();
    }
}
