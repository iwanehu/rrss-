package aplicacion;

import modelo.*;
import servicio.GestorEmpleados;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestorEmpleados gestor = new GestorEmpleados();

        int opcion;
        do {
            System.out.println("\n1. Crear empleados");
            System.out.println("2. Buscar empleado");
            System.out.println("3. Visualizar resumen");
            System.out.println("4. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> crearEmpleados(sc, gestor);
                case 2 -> buscarEmpleado(sc, gestor);
                case 3 -> visualizarResumen(gestor);
                case 4 -> System.out.println("👋 Gracias por usar el sistema RRHH. ¡Hasta pronto!");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 4);
    }

    private static void crearEmpleados(Scanner sc, GestorEmpleados gestor) {
        int creados = 0;
        while (true) {
            System.out.print("Tipo (1-Técnico, 2-Ejecutivo): ");
            int tipo = sc.nextInt();
            sc.nextLine();

            System.out.print("NIF: ");
            String nif = sc.nextLine();
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Apellidos: ");
            String apellidos = sc.nextLine();
            System.out.print("Puesto: ");
            String puesto = sc.nextLine();
            System.out.print("Salario base: ");
            double base = sc.nextDouble();
            sc.nextLine();

            if (tipo == 1) {
                System.out.print("Cualificaciones (separadas por coma): ");
                String[] cualis = sc.nextLine().split(",");
                gestor.añadirEmpleado(new Tecnico(nif, nombre, apellidos, puesto, base, Arrays.asList(cualis)));
            } else {
                System.out.print("Comisiones anuales: ");
                double comisiones = sc.nextDouble();
                sc.nextLine();
                gestor.añadirEmpleado(new Ejecutivo(nif, nombre, apellidos, puesto, base, comisiones));
            }

            creados++;
            if (creados >= 5) {
                System.out.print("¿Deseas seguir creando empleados? (s/n): ");
                if (sc.nextLine().equalsIgnoreCase("n")) break;
            }
        }
    }

    private static void buscarEmpleado(Scanner sc, GestorEmpleados gestor) {
        if (gestor.listar().isEmpty()) {
            System.out.println("⚠️ No hay empleados registrados.");
            return;
        }
        System.out.print("Introduce NIF del empleado: ");
        String nif = sc.nextLine();
        Empleado e = gestor.buscarPorNIF(nif);
        if (e != null) System.out.println(e);
        else System.out.println("Empleado no encontrado.");
    }

    private static void visualizarResumen(GestorEmpleados gestor) {
        if (gestor.listar().isEmpty()) {
            System.out.println("⚠️ No hay empleados registrados.");
            return;
        }
        System.out.println("📋 Resumen de empleados:");
        for (Empleado e : gestor.listar()) {
            System.out.println(e);
        }
    }
}
