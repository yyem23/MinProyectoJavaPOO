package POOI;

import java.util.ArrayList;

public class Empresa {

    private ArrayList<Empleado> empleados;

    public Empresa() {
        empleados = ArchivoEmpresa.cargar();
    }

    public void agregarEmpleado(Empleado e) {
        empleados.add(e);
        ArchivoEmpresa.guardar(empleados);
    }

    public void mostrarEmpleados() {
        for (Empleado e : empleados) {
            e.mostrarInfo();
            System.out.println("----------------");
        }
    }

    // 🔎 BUSCAR
    public void buscarPorNombre(String nombre) {

        for (Empleado e : empleados) {
            if (e.getNombre().equalsIgnoreCase(nombre)) {
                e.mostrarInfo();
                return;
            }
        }
        System.out.println("Empleado no encontrado.");
    }

    // ❌ ELIMINAR
    public void eliminarEmpleado(int id) {

        for (Empleado e : empleados) {
            if (e.getId() == id) {
                empleados.remove(e);
                ArchivoEmpresa.guardar(empleados);
                System.out.println("Empleado eliminado ✅");
                return;
            }
        }

        System.out.println("ID no encontrado.");
    }

    // 📊 ESTADÍSTICAS
    public void estadisticas() {

        if (empleados.isEmpty()) {
            System.out.println("No hay datos.");
            return;
        }

        double total = 0;
        Empleado mejor = empleados.get(0);

        for (Empleado e : empleados) {
            double salario = e.calcularSalarioAnual();
            total += salario;

            if (salario > mejor.calcularSalarioAnual()) {
                mejor = e;
            }
        }

        System.out.println("Total nómina anual: $" + total);
        System.out.println("Promedio salarial: $" + (total / empleados.size()));
        System.out.println("Mejor pagado: " + mejor.getNombre());
    }
}
