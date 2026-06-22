package bank;

import javax.swing.*;
import java.awt.*;

/**
 * VIEW - Ventana principal con menú lateral que incluye:
 * Cuentas | Movimientos | Depositos | Pagos
 */
public class VentanaBank extends JFrame {

    private JButton btnCuentas;
    private JButton btnMovimientos;
    private JButton btnDepositos;
    private JButton btnPagos;

    private JPanel panelCentral;
    private ViewBank viewBank;
    private ViewMovimientos viewMovimientos;

    public VentanaBank() {
        setTitle("Bank");
        setSize(950, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ---- Menú lateral ----
        JPanel panelMenu = new JPanel();
        panelMenu.setLayout(new BoxLayout(panelMenu, BoxLayout.Y_AXIS));
        panelMenu.setBackground(new Color(45, 55, 72));
        panelMenu.setPreferredSize(new Dimension(160, 0));

        JLabel lblTitulo = new JLabel("🏦 Bank", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        panelMenu.add(lblTitulo);

        btnCuentas      = crearBotonMenu("📋  Cuentas");
        btnMovimientos  = crearBotonMenu("📊  Movimientos");
        btnDepositos    = crearBotonMenu("⬆   Depósitos");
        btnPagos        = crearBotonMenu("⬇   Pagos");

        for (JButton b : new JButton[]{btnCuentas, btnMovimientos, btnDepositos, btnPagos}) {
            panelMenu.add(Box.createVerticalStrut(10));
            panelMenu.add(b);
        }
        panelMenu.add(Box.createVerticalGlue());
        add(panelMenu, BorderLayout.WEST);

        // ---- Panel central ----
        panelCentral = new JPanel(new CardLayout());
        viewBank = new ViewBank();
        viewMovimientos = new ViewMovimientos();
        panelCentral.add(viewBank, "CUENTAS");
        panelCentral.add(viewMovimientos, "MOVIMIENTOS");
        add(panelCentral, BorderLayout.CENTER);
    }

    private JButton crearBotonMenu(String texto) {
        JButton btn = new JButton(texto);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setMaximumSize(new Dimension(140, 38));
        btn.setBackground(new Color(74, 85, 104));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    /** Muestra el panel de Cuentas. */
    public void mostrarCuentas() {
        ((CardLayout) panelCentral.getLayout()).show(panelCentral, "CUENTAS");
    }

    /** Muestra el panel de Movimientos. */
    public void mostrarMovimientos() {
        ((CardLayout) panelCentral.getLayout()).show(panelCentral, "MOVIMIENTOS");
    }

    public JButton getBtnCuentas()      { return btnCuentas; }
    public JButton getBtnMovimientos()  { return btnMovimientos; }
    public JButton getBtnDepositos()    { return btnDepositos; }
    public JButton getBtnPagos()        { return btnPagos; }
    public ViewBank getViewBank()       { return viewBank; }
    public ViewMovimientos getViewMovimientos() { return viewMovimientos; }
}
