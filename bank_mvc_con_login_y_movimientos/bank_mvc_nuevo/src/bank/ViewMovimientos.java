package bank;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * VIEW
 * Panel que muestra el historial completo de movimientos (depósitos y retiros).
 * El Controller llama a refrescarTabla() cada vez que hay una operación nueva.
 */
public class ViewMovimientos extends JPanel {

    private DefaultTableModel modeloTabla;
    private JTable tablaMovimientos;
    private JLabel lblResumen;

    public ViewMovimientos() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // ---- Encabezado ----
        JLabel lblTitulo = new JLabel("Historial de Movimientos");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 16));
        add(lblTitulo, BorderLayout.NORTH);

        // ---- Tabla ----
        String[] columnas = {"Fecha / Hora", "Cuenta", "Tipo", "Monto ($)"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tablaMovimientos = new JTable(modeloTabla);
        tablaMovimientos.setRowHeight(26);
        tablaMovimientos.getTableHeader().setReorderingAllowed(false);
        tablaMovimientos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Colorear filas: verde depósito, rojo retiro
        tablaMovimientos.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    String tipo = (String) table.getValueAt(row, 2);
                    if ("Depósito".equals(tipo)) {
                        c.setBackground(new Color(220, 255, 220)); // verde suave
                    } else {
                        c.setBackground(new Color(255, 220, 220)); // rojo suave
                    }
                } else {
                    c.setBackground(table.getSelectionBackground());
                }
                return c;
            }
        });

        JScrollPane scroll = new JScrollPane(tablaMovimientos);
        scroll.setBorder(BorderFactory.createTitledBorder("Movimientos registrados"));
        add(scroll, BorderLayout.CENTER);

        // ---- Resumen inferior ----
        lblResumen = new JLabel("Total: 0 movimientos");
        lblResumen.setFont(new Font("SansSerif", Font.ITALIC, 12));
        lblResumen.setBorder(BorderFactory.createEmptyBorder(5, 5, 0, 0));
        add(lblResumen, BorderLayout.SOUTH);
    }

    /**
     * El Controller llama este método con la lista completa de movimientos
     * cada vez que se realiza una nueva operación o se cambia a esta vista.
     */
    public void refrescarTabla(List<Movimiento> movimientos) {
        modeloTabla.setRowCount(0);
        for (Movimiento m : movimientos) {
            modeloTabla.addRow(new Object[]{
                    m.getFechaHoraFormateada(),
                    m.getNumeroCuenta(),
                    m.getTipoTexto(),
                    String.format("%.2f", m.getMonto())
            });
        }
        lblResumen.setText("Total: " + movimientos.size() + " movimiento(s)");
    }
}
