package Main;

import java.util.ArrayList;

public class Cuenta {
    private String usuario;
    private String pin;
    private double saldo;
    private ArrayList<String> historial = new ArrayList<>();

    public Cuenta(String usuario, String pin, double saldo){
        this.usuario = usuario;
        this.pin = pin;
        this.saldo = saldo;
    }

    public String getUsuario(){ return usuario; }
    public String getPin(){ return pin; }
    public double getSaldo(){ return saldo; }

    public void setSaldo(double nuevoSaldo) {
        this.saldo = nuevoSaldo;
    }

    public ArrayList<String> getHistorial() {
        return historial;
    }

    public void agregarMovimiento(String movimiento) {
        historial.add(movimiento);
    }
}