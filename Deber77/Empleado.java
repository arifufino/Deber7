package Deber77;

class Empleado extends Persona {
    public Empleado(String nombre, String cedula, String direccion, String telefono) {
        super(nombre, cedula, direccion, telefono);
    }

    public boolean autenticarEmpleado(String usuario, String clave) {
        return "admin".equals(usuario) && "admin".equals(clave); // Simulación
    }

    public void crearCuentaParaCliente(Cliente cliente, String tipo) {
        cliente.registrarCuenta(tipo);
    }

    public void modificarDatosCliente(Cliente cliente) {
        cliente.setDireccion("Nueva dirección");
        cliente.setTelefono("Nuevo teléfono");
        System.out.println("Datos modificados para " + cliente.getNombre());
    }

    public void registrarPrestamo(Cliente cliente, double monto) {
        cliente.solicitarPrestamo(monto);
    }

    public void cerrarCuenta(Cliente cliente, Cuenta cuenta) {
        System.out.println("Cuenta " + cuenta.getNumero() + " cerrada para " + cliente.getNombre());
    }

    @Override
    public void mostrarRol() {
        System.out.println("Rol: Empleado"); // Base, sobrescrito en subclases
    }
}