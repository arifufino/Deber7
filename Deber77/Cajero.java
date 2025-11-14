package Deber77;

class Cajero extends Empleado {
    public Cajero(String nombre, String cedula, String direccion, String telefono) {
        super(nombre, cedula, direccion, telefono);
    }

    public void procesarRetiro(Cliente cliente, double monto) {
        System.out.println("Retiro de $" + monto + " para " + cliente.getNombre());
    }

    public void consultarSaldo(Cliente cliente) {
        System.out.println("Saldo para " + cliente.getNombre() + ": $1000");
    }

    public void procesarDeposito(Cliente cliente, double monto) {
        System.out.println("Depósito de $" + monto + " para " + cliente.getNombre());
    }

    @Override
    public void mostrarRol() {
        System.out.println("Rol: Cajero");
    }
}