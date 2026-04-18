import java.util.HashMap;
import java.util.Map;

public class Banco {
    private Map<String, Double> cuentas = new HashMap<>();

    public void crearCuenta(String numeroCuenta, double saldoInicial) {
        if (cuentas.containsKey(numeroCuenta)) {
            System.out.println("La cuenta ya existe: " + numeroCuenta);
        } else {
            cuentas.put(numeroCuenta, saldoInicial);
            System.out.println("Cuenta creada: " + numeroCuenta +
                    " | Saldo inicial: $" + saldoInicial);
        }
    }

    public void consultarSaldo(String numeroCuenta) {
        if (cuentas.containsKey(numeroCuenta)) {
            System.out.println("Saldo de la cuenta " + numeroCuenta +
                    ": $" + cuentas.get(numeroCuenta));
        } else {
            System.out.println("Cuenta no encontrada: " + numeroCuenta);
        }
    }

    public void actualizarSaldo(String numeroCuenta, double nuevoSaldo) {
        if (cuentas.containsKey(numeroCuenta)) {
            cuentas.put(numeroCuenta, nuevoSaldo);
            System.out.println("Saldo actualizado para " + numeroCuenta +
                    ": $" + nuevoSaldo);
        } else {
            System.out.println("Cuenta no encontrada: " + numeroCuenta);
        }
    }

    public static void main(String[] args) {
        Banco banco = new Banco();
        banco.crearCuenta("001-2345", 500000.0);
        banco.crearCuenta("002-6789", 1200000.0);
        banco.crearCuenta("001-2345", 300000.0); // ya existe
        banco.consultarSaldo("001-2345");
        banco.actualizarSaldo("001-2345", 750000.0);
        banco.consultarSaldo("001-2345");
        banco.consultarSaldo("999-0000"); // no existe
    }
}