package Main;
import Main.Exceptions.cuentaInexistenteException;
import Main.Exceptions.saldoInsuficienteException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CuentasBanco banco = new CuentasBanco();
        Transacciones cajero = new Transacciones();

        System.out.println("Bienvenido al Banco Java");
        System.out.print("Ingrese su usuario: ");
        String usuarioInput = scanner.nextLine();

        try {
            Cuenta cuentaActual = banco.buscarCuenta(usuarioInput);

            System.out.print("Ingrese su PIN: ");
            String pinInput = scanner.nextLine();

            if (cuentaActual.getPin().equals(pinInput)) {

                int option = 0;
                do {
                    System.out.println("\n======= Cajero Automatico: " + cuentaActual.getUsuario() + " =======");
                    System.out.println("1. Ver saldo");
                    System.out.println("2. Depositar");
                    System.out.println("3. Retirar");
                    System.out.println("4. Ver Historial");
                    System.out.println("5. Salir");
                    System.out.print("Opción: ");

                    option = scanner.nextInt();

                    switch (option) {
                        case 1:
                            System.out.println("Su saldo actual es: $" + cuentaActual.getSaldo());
                            break;
                        case 2:
                            System.out.print("Monto a depositar: ");
                            double deposito = scanner.nextDouble();
                            cajero.depositar(cuentaActual, deposito);
                            break;
                        case 3:
                            System.out.print("Monto a retirar: ");
                            double retiro = scanner.nextDouble();
                            try {
                                cajero.retirar(cuentaActual, retiro);
                            } catch (saldoInsuficienteException e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                            break;
                        case 4:
                            cajero.mostrarHistorial(cuentaActual);
                            break;
                        case 5:
                            System.out.println("Gracias por usar nuestro banco.");
                            break;
                        default:
                            System.out.println("Opción no válida.");
                    }
                } while (option != 5);

            } else {
                System.out.println("ERROR: PIN incorrecto.");
            }

        } catch (cuentaInexistenteException e) {
            System.out.println("ERROR DE ACCESO: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}