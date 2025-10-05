package modelo;

import java.io.Serializable;
import java.util.Random;

public class Nomina implements Serializable {
    private double salarioBase;
    private double plus = 250.0;
    private double complementos = 150.0;
    private double irpf;

    public Nomina(double salarioBase) {
        this.salarioBase = salarioBase;
        this.irpf = calcularIRPF();
    }

    private double calcularIRPF() {
        Random rand = new Random();
        return salarioBase * (0.10 + rand.nextDouble() * 0.08); // entre 10% y 18%
    }

    public double calcularSalarioNeto() {
        return salarioBase + plus + complementos - irpf;
    }

    @Override
    public String toString() {
        return "Base: " + salarioBase + ", Plus: " + plus + ", Complementos: " + complementos + ", IRPF: " + irpf;
    }
}
