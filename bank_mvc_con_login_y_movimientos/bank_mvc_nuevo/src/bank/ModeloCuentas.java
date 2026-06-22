package bank;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * MODEL
 * Administra la colección de cuentas y el historial de movimientos.
 */
public class ModeloCuentas {

    private List<Cuenta> cuentas;
    private List<Movimiento> movimientos;

    public ModeloCuentas() {
        cuentas = new ArrayList<>();
        movimientos = new ArrayList<>();
        cargarDatosDemo();
    }

    private void cargarDatosDemo() {
        cuentas.add(new Cuenta("1001", 500.00));
        cuentas.add(new Cuenta("1002", 1200.00));
        cuentas.add(new Cuenta("1003", 300.00));
    }

    public List<Cuenta> getCuentas() { return cuentas; }

    /** Devuelve copia inmutable para que la vista no modifique la lista. */
    public List<Movimiento> getMovimientos() {
        return Collections.unmodifiableList(movimientos);
    }

    public Cuenta buscarCuenta(String numeroCuenta) {
        for (Cuenta c : cuentas) {
            if (c.getNumeroCuenta().equals(numeroCuenta)) return c;
        }
        return null;
    }

    public boolean existeCuenta(String numeroCuenta) {
        return buscarCuenta(numeroCuenta) != null;
    }

    public void agregarCuenta(String numeroCuenta, double saldoInicial) {
        cuentas.add(new Cuenta(numeroCuenta, saldoInicial));
    }

    /** Realiza un depósito y registra el movimiento. */
    public boolean depositar(String numeroCuenta, double monto) {
        Cuenta c = buscarCuenta(numeroCuenta);
        if (c == null || monto <= 0) return false;
        c.aplicarDeposito(monto);
        movimientos.add(new Movimiento(Movimiento.Tipo.DEPOSITO, numeroCuenta, monto));
        return true;
    }

    /** Realiza un retiro/pago y registra el movimiento. */
    public boolean pagar(String numeroCuenta, double monto) {
        Cuenta c = buscarCuenta(numeroCuenta);
        if (c == null || monto <= 0) return false;
        boolean ok = c.aplicarRetiro(monto);
        if (ok) {
            movimientos.add(new Movimiento(Movimiento.Tipo.RETIRO, numeroCuenta, monto));
        }
        return ok;
    }
}
