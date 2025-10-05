package servicio;

import modelo.Empleado;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestorEmpleados {
    private static final String FICHERO = "empleados.dat";
    private List<Empleado> empleados = new ArrayList<>();

    public GestorEmpleados() {
        cargar();
    }

    public void añadirEmpleado(Empleado e) {
        empleados.add(e);
        guardar();
    }

    public Empleado buscarPorNIF(String nif) {
        for (Empleado e : empleados) {
            if (e.getNif().equalsIgnoreCase(nif)) return e;
        }
        return null;
    }

    public List<Empleado> listar() {
        return empleados;
    }

    private void guardar() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FICHERO))) {
            oos.writeObject(empleados);
        } catch (IOException e) {
            System.out.println("Error al guardar empleados.");
        }
    }

    @SuppressWarnings("unchecked")
    private void cargar() {
        File f = new File(FICHERO);
        if (!f.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            empleados = (List<Empleado>) ois.readObject();
        } catch (Exception e) {
            System.out.println("Error al cargar empleados.");
        }
    }
}
