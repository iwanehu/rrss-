package modelo;

public class Ejecutivo extends Empleado {
    private double comisionesAnuales;

    public Ejecutivo(String nif, String nombre, String apellidos, String puesto, double salarioBase, double comisionesAnuales) {
        super(nif, nombre, apellidos, puesto, salarioBase);
        this.comisionesAnuales = comisionesAnuales;
    }

    @Override
    public double calcularSalarioMensual() {
        return nomina.calcularSalarioNeto() + (comisionesAnuales / 12);
    }

    @Override
    public String toString() {
        return super.toString() + " - Comisiones anuales: " + comisionesAnuales;
    }
}
