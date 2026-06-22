package bank;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * MODEL
 * Representa un movimiento individual (depósito o retiro) en una cuenta.
 * Guarda el tipo, el número de cuenta, el monto y la fecha/hora exacta.
 */
public class Movimiento {

    public enum Tipo { DEPOSITO, RETIRO }

    private static final DateTimeFormatter FORMATO =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final Tipo tipo;
    private final String numeroCuenta;
    private final double monto;
    private final LocalDateTime fechaHora;

    public Movimiento(Tipo tipo, String numeroCuenta, double monto) {
        this.tipo = tipo;
        this.numeroCuenta = numeroCuenta;
        this.monto = monto;
        this.fechaHora = LocalDateTime.now();
    }

    public Tipo getTipo()            { return tipo; }
    public String getNumeroCuenta()  { return numeroCuenta; }
    public double getMonto()         { return monto; }

    public String getFechaHoraFormateada() {
        return fechaHora.format(FORMATO);
    }

    public String getTipoTexto() {
        return tipo == Tipo.DEPOSITO ? "Depósito" : "Retiro";
    }
}
