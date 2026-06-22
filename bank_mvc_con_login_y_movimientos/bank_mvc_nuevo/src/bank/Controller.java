package bank;

import javax.swing.JOptionPane;

/**
 * CONTROLLER
 * Conecta el modelo con las dos vistas (ViewBank y ViewMovimientos).
 * Escucha los botones del menú lateral y de los paneles de operaciones.
 */
public class Controller {

    private ModeloCuentas modelo;
    private VentanaBank ventana;

    public Controller(ModeloCuentas modelo, VentanaBank ventana) {
        this.modelo = modelo;
        this.ventana = ventana;
        inicializarEventos();
        actualizarVistaCuentas();
    }

    private void inicializarEventos() {
        ViewBank view = ventana.getViewBank();

        // --- Botones del menú lateral ---
        ventana.getBtnCuentas().addActionListener(e -> {
            actualizarVistaCuentas();
            ventana.mostrarCuentas();
        });

        ventana.getBtnMovimientos().addActionListener(e -> {
            actualizarVistaMovimientos();
            ventana.mostrarMovimientos();
        });

        // Depósitos y Pagos muestran la vista de cuentas con el foco listo
        ventana.getBtnDepositos().addActionListener(e -> {
            actualizarVistaCuentas();
            ventana.mostrarCuentas();
        });

        ventana.getBtnPagos().addActionListener(e -> {
            actualizarVistaCuentas();
            ventana.mostrarCuentas();
        });

        // --- Botones dentro de ViewBank ---
        view.getBtnNuevaCuenta().addActionListener(e -> crearCuenta());
        view.getBtnDepositar().addActionListener(e -> realizarDeposito());
        view.getBtnPagar().addActionListener(e -> realizarPago());
    }

    private void crearCuenta() {
        ViewBank view = ventana.getViewBank();
        String numeroCuenta = view.getNumeroCuentaIngresado();

        if (numeroCuenta.isEmpty()) {
            JOptionPane.showMessageDialog(ventana, "Ingresa un número de cuenta.", "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (modelo.existeCuenta(numeroCuenta)) {
            JOptionPane.showMessageDialog(ventana, "Esa cuenta ya existe.", "Cuenta duplicada", JOptionPane.WARNING_MESSAGE);
            return;
        }

        modelo.agregarCuenta(numeroCuenta, 0.0);
        view.limpiarCampos();
        actualizarVistaCuentas();
    }

    private void realizarDeposito() {
        ViewBank view = ventana.getViewBank();
        String numeroCuenta = view.getNumeroCuentaIngresado();
        double monto = parsearMonto(view.getMontoIngresado());

        if (numeroCuenta.isEmpty() || monto <= 0) {
            JOptionPane.showMessageDialog(ventana, "Ingresa una cuenta válida y un monto mayor a 0.", "Datos inválidos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean ok = modelo.depositar(numeroCuenta, monto);
        if (!ok) {
            JOptionPane.showMessageDialog(ventana, "No se encontró la cuenta " + numeroCuenta + ".", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        view.limpiarCampos();
        actualizarVistaCuentas();
        // También refrescar movimientos en segundo plano para que esté listo al cambiar
        actualizarVistaMovimientos();
    }

    private void realizarPago() {
        ViewBank view = ventana.getViewBank();
        String numeroCuenta = view.getNumeroCuentaIngresado();
        double monto = parsearMonto(view.getMontoIngresado());

        if (numeroCuenta.isEmpty() || monto <= 0) {
            JOptionPane.showMessageDialog(ventana, "Ingresa una cuenta válida y un monto mayor a 0.", "Datos inválidos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!modelo.existeCuenta(numeroCuenta)) {
            JOptionPane.showMessageDialog(ventana, "No se encontró la cuenta " + numeroCuenta + ".", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean ok = modelo.pagar(numeroCuenta, monto);
        if (!ok) {
            JOptionPane.showMessageDialog(ventana, "Saldo insuficiente en la cuenta " + numeroCuenta + ".", "Operación rechazada", JOptionPane.ERROR_MESSAGE);
            return;
        }

        view.limpiarCampos();
        actualizarVistaCuentas();
        actualizarVistaMovimientos();
    }

    private double parsearMonto(String texto) {
        try { return Double.parseDouble(texto); }
        catch (NumberFormatException e) { return -1; }
    }

    private void actualizarVistaCuentas() {
        ventana.getViewBank().refrescarTabla(modelo.getCuentas());
    }

    private void actualizarVistaMovimientos() {
        ventana.getViewMovimientos().refrescarTabla(modelo.getMovimientos());
    }
}
