package Deber77;

class BalconServicios extends Empleado {
    public BalconServicios(String nombre, String cedula, String direccion, String telefono) {
        super(nombre, cedula, direccion, telefono);
    }

    public Cliente registrarNuevoCliente() {
        return new Cliente("Nuevo Cliente", "1234567890", "Dirección", "1234567");
    }

    public void actualizarDatosCliente(Cliente cliente) {
        modificarDatosCliente(cliente);
    }

    @Override
    public void mostrarRol() {
        System.out.println("Rol: Balcón de Servicios");
    }
}