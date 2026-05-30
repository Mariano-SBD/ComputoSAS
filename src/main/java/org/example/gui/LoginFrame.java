package org.example.gui;

import org.example.dao.UsuarioDAO;
import org.example.modelos.Usuario;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JButton btnEntrar;

    public LoginFrame() {
        setTitle("Cómputo S.A.S - Iniciar Sesión");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Panel principal
        JPanel panel = new JPanel();
        panel.setBackground(new Color(30, 30, 45));
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // Título
        JLabel titulo = new JLabel("CÓMPUTO S.A.S");
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setForeground(new Color(0, 200, 255));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(titulo, gbc);

        // Subtítulo
        JLabel sub = new JLabel("Panel Administrativo");
        sub.setFont(new Font("Arial", Font.PLAIN, 12));
        sub.setForeground(Color.LIGHT_GRAY);
        gbc.gridy = 1;
        panel.add(sub, gbc);

        // Usuario
        gbc.gridwidth = 1;
        gbc.gridy = 2; gbc.gridx = 0;
        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setForeground(Color.WHITE);
        panel.add(lblUsuario, gbc);

        gbc.gridx = 1;
        txtUsuario = new JTextField(15);
        panel.add(txtUsuario, gbc);

        // Contraseña
        gbc.gridy = 3; gbc.gridx = 0;
        JLabel lblPass = new JLabel("Contraseña:");
        lblPass.setForeground(Color.WHITE);
        panel.add(lblPass, gbc);

        gbc.gridx = 1;
        txtContrasena = new JPasswordField(15);
        panel.add(txtContrasena, gbc);

        // Botón
        gbc.gridy = 4; gbc.gridx = 0; gbc.gridwidth = 2;
        btnEntrar = new JButton("ENTRAR");
        btnEntrar.setBackground(new Color(0, 200, 255));
        btnEntrar.setForeground(Color.BLACK);
        btnEntrar.setFont(new Font("Arial", Font.BOLD, 14));
        btnEntrar.setPreferredSize(new Dimension(150, 35));
        btnEntrar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        panel.add(btnEntrar, gbc);

        add(panel);

        // Acción del botón
        btnEntrar.addActionListener(e -> {
            String usuario = txtUsuario.getText().trim();
            String contrasena = new String(txtContrasena.getPassword()).trim();

            if (usuario.isEmpty() || contrasena.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Por favor completa todos los campos",
                        "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            UsuarioDAO dao = new UsuarioDAO();
            Usuario u = dao.login(usuario, contrasena);

            if (u != null) {
                JOptionPane.showMessageDialog(this,
                        "¡Bienvenido, " + u.getNombre() + "!",
                        "Acceso concedido", JOptionPane.INFORMATION_MESSAGE);
                dispose();
                new MenuPrincipalFrame(u).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Usuario o contraseña incorrectos",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}