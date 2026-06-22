package bank;

import javax.swing.*;
import java.awt.*;

/**
 * VIEW - Pantalla de Login
 * Muestra un formulario de usuario y contraseña antes de entrar al sistema.
 * Si las credenciales son correctas abre VentanaBank y se cierra.
 */
public class VentanaLogin extends JFrame {

    // Credenciales hardcoded para demostración (en producción vendrían del modelo)
    private static final String USUARIO_VALIDO   = "admin";
    private static final String CONTRASENA_VALIDA = "1234";

    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JButton btnIngresar;
    private JLabel lblMensaje;

    public VentanaLogin() {
        setTitle("Bank - Iniciar Sesión");
        setSize(380, 260);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        construirUI();
    }

    private void construirUI() {
        // Panel principal con fondo gris claro
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(45, 55, 72));

        // Encabezado
        JLabel lblTitulo = new JLabel("🏦  BANCO MVC", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        panelPrincipal.add(lblTitulo, BorderLayout.NORTH);

        // Formulario
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(BorderFactory.createEmptyBorder(20, 30, 10, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 5, 6, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        panelForm.add(new JLabel("Usuario:"), gbc);
        gbc.gridx = 1;
        txtUsuario = new JTextField(15);
        panelForm.add(txtUsuario, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panelForm.add(new JLabel("Contraseña:"), gbc);
        gbc.gridx = 1;
        txtContrasena = new JPasswordField(15);
        panelForm.add(txtContrasena, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        btnIngresar = new JButton("Ingresar");
        btnIngresar.setBackground(new Color(45, 55, 72));
        btnIngresar.setForeground(Color.WHITE);
        btnIngresar.setFocusPainted(false);
        panelForm.add(btnIngresar, gbc);

        gbc.gridy = 3;
        lblMensaje = new JLabel("", SwingConstants.CENTER);
        lblMensaje.setForeground(Color.RED);
        panelForm.add(lblMensaje, gbc);

        panelPrincipal.add(panelForm, BorderLayout.CENTER);

        JLabel lblHint = new JLabel("Usuario: admin  |  Contraseña: 1234", SwingConstants.CENTER);
        lblHint.setFont(new Font("SansSerif", Font.ITALIC, 10));
        lblHint.setForeground(new Color(180, 180, 180));
        lblHint.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
        panelPrincipal.add(lblHint, BorderLayout.SOUTH);

        setContentPane(panelPrincipal);

        // Acción del botón (y Enter en contraseña)
        btnIngresar.addActionListener(e -> intentarLogin());
        txtContrasena.addActionListener(e -> intentarLogin());
    }

    private void intentarLogin() {
        String usuario = txtUsuario.getText().trim();
        String contrasena = new String(txtContrasena.getPassword()).trim();

        if (USUARIO_VALIDO.equals(usuario) && CONTRASENA_VALIDA.equals(contrasena)) {
            // Login exitoso: abrir sistema bancario
            SwingUtilities.invokeLater(() -> {
                ModeloCuentas modelo = new ModeloCuentas();
                VentanaBank ventana = new VentanaBank();
                new Controller(modelo, ventana);
                ventana.setVisible(true);
            });
            dispose(); // cerrar ventana de login
        } else {
            lblMensaje.setText("Usuario o contraseña incorrectos.");
            txtContrasena.setText("");
        }
    }
}
