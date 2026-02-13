package Main;
import Main.Exceptions.cuentaInexistenteException;
import java.util.HashMap;

public class CuentasBanco {
    HashMap<String ,Cuenta> baseDeDatos = new HashMap<>();

    public CuentasBanco(){
        baseDeDatos.put("Alexis", new Cuenta("Alexis", "123", 1000));
        baseDeDatos.put("Juan", new Cuenta("Juan", "987", 300));
        baseDeDatos.put("Maik", new Cuenta("Maik", "345", 2000));
    }

    public Cuenta buscarCuenta(String titular) throws cuentaInexistenteException {
        for (Cuenta cuenta : baseDeDatos.values()) {
            if (cuenta.getUsuario().equalsIgnoreCase(titular)){
                return cuenta;
            }
        }
        throw new cuentaInexistenteException("La cuenta ingresada no existe en el sistema");
    }
}