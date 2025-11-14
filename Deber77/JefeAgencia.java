package Deber77;

class JefeAgencia extends Empleado {
    public JefeAgencia(String nombre, String cedula, String direccion, String telefono) {
        super(nombre, cedula, direccion, telefono);
    }

    public boolean aprobarPrestamo(Cliente cliente, double monto) {
        System.out.println("Préstamo de $" + monto + " aprobado para " + cliente.getNombre());
        return true;
    }

    public void generarReporteOperaciones() {
        System.out.println("Reporte generado.");
    }

    public void evaluarEmpleado(Empleado empleado) {
        System.out.println("Evaluación de " + empleado.getNombre() + ": Aprobado.");
    }

    @Override
    public void mostrarRol() {
        System.out.println("Rol: Jefe de Agencia");
    }
}