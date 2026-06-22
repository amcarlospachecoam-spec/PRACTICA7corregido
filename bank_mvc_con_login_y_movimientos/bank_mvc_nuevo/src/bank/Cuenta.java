package bank;

/**
 * MODEL
 * Representa una cuenta bancaria con sus movimientos.
 * Esta es la clase de datos pura: no sabe nada de la vista ni del controlador.
 */
public class Cuenta {

    private String numeroCuenta;
    private double deposito;
    private double retiro;
    private double saldo;

    public Cuenta(String numeroCuenta, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.deposito = 0.0;
        this.retiro = 0.0;
        this.saldo = saldoInicial;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public double getDeposito() {
        return deposito;
    }

    public void setDeposito(double deposito) {
        this.deposito = deposito;
    }

    public double getRetiro() {
        return retiro;
    }

    public void setRetiro(double retiro) {
        this.retiro = retiro;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    /** Aplica un depósito: suma al saldo y registra el monto depositado. */
    public void aplicarDeposito(double monto) {
        this.deposito += monto;
        this.saldo += monto;
    }

    /**
     * Aplica un retiro/pago: resta del saldo y registra el monto retirado.
     * Devuelve false si no hay saldo suficiente.
     */
    public boolean aplicarRetiro(double monto) {
        if (monto > this.saldo) {
            return false;
        }
        this.retiro += monto;
        this.saldo -= monto;
        return true;
    }
}
