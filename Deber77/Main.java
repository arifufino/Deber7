package Deber77;

import java.util.Scanner;

public class Main {
    private static Cliente cliente; // Compartido para simplicidad

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- Menú Principal ---");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Ingresar como cliente");
            System.out.println("3. Ingresar como empleado");
            System.out.println("0. Salir");
            System.out.print("Seleccione: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número válido.");
                opcion = -1;
                continue;
            }

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Cédula: ");
                    String cedula = scanner.nextLine();
                    System.out.print("Dirección: ");
                    String dir = scanner.nextLine();
                    System.out.print("Teléfono: ");
                    String tel = scanner.nextLine();
                    cliente = new Cliente(nombre, cedula, dir, tel);
                    cliente.mostrarRol();
                    break;
                case 2:
                    if (cliente != null && cliente.ingresarAlSistema()) {
                        System.out.println("Opciones cliente: abrir cuenta, ver saldo, solicitar préstamo.");
                        cliente.verResumenFinanciero();
                    } else {
                        System.out.println("Registre un cliente primero.");
                    }
                    break;
                case 3:
                    System.out.print("Usuario: ");
                    String user = scanner.nextLine();
                    System.out.print("Clave: ");
                    String pass = scanner.nextLine();
                    Cajero cajero = new Cajero("Cajero Ejemplo", "0987654321", "Dir", "Tel");
                    if (cajero.autenticarEmpleado(user, pass)) {
                        System.out.println("Autenticado. Ej: Depósito.");
                        if (cliente != null) cajero.procesarDeposito(cliente, 500.0);
                        else System.out.println("Registre cliente.");
                    } else {
                        System.out.println("Acceso denegado.");
                    }
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);

        scanner.close();
    }
}