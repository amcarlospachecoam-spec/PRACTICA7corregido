package bank;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * VIEW
 * Equivale a "view_bank" en el diagrama: el panel con la tabla "tb_cuentas"
 * que muestra columnas Cuenta | Depósito | Retiro | Saldo.
 * Esta clase solo se encarga de DIBUJAR datos; no contiene lógica de negocio.
 * El Controller es quien le pide que se actualice (refrescarTabla).
 */
public class ViewBank extends JPanel {

    private JTable tablaCuentas;
    private DefaultTableModel modeloTabla;

    private JTextField txtCuenta;
    private JTextField txtMonto;
    private JButton btnDepositar;
    private JButton btnPagar;
    private JButton btnNuevaCuenta;

    public ViewBank() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // ---- Tabla tb_cuentas ----
        String[] columnas = {"Cuenta", "Depósito", "Retiro", "Saldo"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaCuentas = new JTable(modeloTabla);
        tablaCuentas.setRowHeight(24);
        tablaCuentas.getTableHeader().setReorderingAllowed(false);
        JScrollPane scrollTabla = new JScrollPane(tablaCuentas);
        scrollTabla.setBorder(BorderFactory.createTitledBorder("tb_cuentas"));

        add(scrollTabla, BorderLayout.CENTER);

        // ---- Panel inferior de operaciones (depósito / pago) ----
        JPanel panelOperaciones = new JPanel(new GridBagLayout());
        panelOperaciones.setBorder(BorderFactory.createTitledBorder("Operación"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        panelOperaciones.add(new JLabel("N° Cuenta:"), gbc);
        gbc.gridx = 1;
        txtCuenta = new JTextField(10);
        panelOperaciones.add(txtCuenta, gbc);

        gbc.gridx = 2;
        panelOperaciones.add(new JLabel("Monto:"), gbc);
        gbc.gridx = 3;
        txtMonto = new JTextField(10);
        panelOperaciones.add(txtMonto, gbc);

        gbc.gridx = 4;
        btnNuevaCuenta = new JButton("Nueva cuenta");
        panelOperaciones.add(btnNuevaCuenta, gbc);

        gbc.gridx = 5;
        btnDepositar = new JButton("Depositar");
        panelOperaciones.add(btnDepositar, gbc);

        gbc.gridx = 6;
        btnPagar = new JButton("Pagar / Retirar");
        panelOperaciones.add(btnPagar, gbc);

        add(panelOperaciones, BorderLayout.SOUTH);
    }

    /** El Controller llama esto cada vez que cambian los datos del Model. */
    public void refrescarTabla(java.util.List<Cuenta> cuentas) {
        modeloTabla.setRowCount(0);
        for (Cuenta c : cuentas) {
            modeloTabla.addRow(new Object[]{
                    c.getNumeroCuenta(),
                    String.format("%.2f", c.getDeposito()),
                    String.format("%.2f", c.getRetiro()),
                    String.format("%.2f", c.getSaldo())
            });
        }
    }

    public String getNumeroCuentaIngresado() {
        return txtCuenta.getText().trim();
    }

    public String getMontoIngresado() {
        return txtMonto.getText().trim();
    }

    public void limpiarCampos() {
        txtCuenta.setText("");
        txtMonto.setText("");
    }

    public JButton getBtnDepositar() {
        return btnDepositar;
    }

    public JButton getBtnPagar() {
        return btnPagar;
    }

    public JButton getBtnNuevaCuenta() {
        return btnNuevaCuenta;
    }
}
