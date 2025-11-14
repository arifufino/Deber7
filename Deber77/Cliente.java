package Deber77;

class Cliente extends Persona {
    public Cliente(String nombre, String cedula, String direccion, String telefono) {
        super(nombre, cedula, direccion, telefono);
    }

    public boolean ingresarAlSistema() {
        return true;
    }

    public void registrarCuenta(String tipo) {
        System.out.println("Cuenta de tipo " + tipo + " registrada para " + getNombre());
    }

    public void solicitarPrestamo(double monto) {
        System.out.println("Préstamo de $" + monto + " solicitado por " + getNombre());
    }

    public void agregarTarjetaCredito(TarjetaCredito tarjeta) {
        System.out.println("Tarjeta agregada: " + tarjeta.getNumero());
    }

    public void verResumenFinanciero() {
        System.out.println("Resumen para " + getNombre() + ": Saldo disponible.");
    }

    @Override
    public void mostrarRol() {
        System.out.println("Rol: Cliente");
    }
}