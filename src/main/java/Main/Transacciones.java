package Main;
import Main.Exceptions.saldoInsuficienteException;

public class Transacciones {

    public void depositar(Cuenta cuenta, double monto) {
        if (monto > 0) {
            double nuevoSaldo = cuenta.getSaldo() + monto;
            cuenta.setSaldo(nuevoSaldo);
            cuenta.agregarMovimiento("Depósito: +$" + monto + " | Nuevo Saldo: $" + nuevoSaldo);
            System.out.println("Depósito exitoso.");
        } else {
            System.out.println("El monto debe ser positivo.");
        }
    }

    public void retirar(Cuenta cuenta, double monto) throws saldoInsuficienteException {
        if (monto > cuenta.getSaldo()) {
            throw new saldoInsuficienteException("Saldo insuficiente. Tienes $" + cuenta.getSaldo());
        }
        double nuevoSaldo = cuenta.getSaldo() - monto;
        cuenta.setSaldo(nuevoSaldo);
        cuenta.agregarMovimiento("Retiro: -$" + monto + " | Nuevo Saldo: $" + nuevoSaldo);
        System.out.println("Retiro exitoso. Recoja su dinero.");
    }

    public void mostrarHistorial(Cuenta cuenta) {
        System.out.println("\n--- Historial de " + cuenta.getUsuario() + " ---");
        for (String mov : cuenta.getHistorial()) {
            System.out.println(mov);
        }
    }
}