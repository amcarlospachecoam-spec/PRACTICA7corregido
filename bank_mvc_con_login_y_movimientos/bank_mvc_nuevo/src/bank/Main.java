package bank;

import javax.swing.SwingUtilities;

/**
 * Punto de entrada.
 * Ahora arranca con la pantalla de Login en vez de abrir el banco directamente.
 * El Login es quien crea el Model, la VentanaBank y el Controller si el acceso es correcto.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaLogin login = new VentanaLogin();
            login.setVisible(true);
        });
    }
}
