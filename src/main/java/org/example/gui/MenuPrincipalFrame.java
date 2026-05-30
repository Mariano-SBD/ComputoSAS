package org.example.gui;

import org.example.modelos.Usuario;

import javax.swing.*;
import java.awt.*;

public class MenuPrincipalFrame extends JFrame {

    private Usuario usuarioActual;

    public MenuPrincipalFrame(Usuario usuario) {
        this.usuarioActual = usuario;

        setTitle("Cómputo S.A.S - Sistema de Gestión");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel principal
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(20, 20, 35));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(0, 150, 200));
        header.setPreferredSize(new Dimension(0, 60));

        JLabel titulo = new JLabel("  CÓMPUTO S.A.S - Sistema de Gestión Corporativa");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);
        header.add(titulo, BorderLayout.WEST);

        JLabel lblUsuario = new JLabel("Usuario: " + usuario.getNombre() + "  ");
        lblUsuario.setFont(new Font("Arial", Font.PLAIN, 12));
        lblUsuario.setForeground(Color.WHITE);
        header.add(lblUsuario, BorderLayout.EAST);

        // Panel de botones del menú
        JPanel menuPanel = new JPanel(new GridBagLayout());
        menuPanel.setBackground(new Color(20, 20, 35));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);

        // Título bienvenida
        JLabel bienvenida = new JLabel("¿Qué deseas hacer hoy?");
        bienvenida.setFont(new Font("Arial", Font.BOLD, 20));
        bienvenida.setForeground(Color.WHITE);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 3;
        menuPanel.add(bienvenida, gbc);

        // Botones
        gbc.gridwidth = 1;
        gbc.gridy = 1;

        gbc.gridx = 0;
        menuPanel.add(crearBoton("🛒  Nueva Venta", new Color(0, 180, 100), e -> {
            new VentaFrame(usuarioActual).setVisible(true);
        }), gbc);

        gbc.gridx = 1;
        menuPanel.add(crearBoton("📦  Inventario", new Color(200, 100, 0), e -> {
            new InventarioFrame().setVisible(true);
        }), gbc);

        gbc.gridx = 2;
        menuPanel.add(crearBoton("👥  Clientes", new Color(100, 0, 200), e -> {
            new ClientesFrame().setVisible(true);
        }), gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        menuPanel.add(crearBoton("🏭  Proveedores", new Color(200, 0, 100), e -> {
            new ProveedoresFrame().setVisible(true);
        }), gbc);

        gbc.gridx = 1;
        menuPanel.add(crearBoton("📋  Ventas Pendientes", new Color(150, 150, 0), e -> {
            new PendientesFrame().setVisible(true);
        }), gbc);

        gbc.gridx = 2;
        menuPanel.add(crearBoton("📊  Historial Ventas", new Color(0, 100, 200), e -> {
            new HistorialVentasFrame().setVisible(true);
        }), gbc);

        panel.add(header, BorderLayout.NORTH);
        panel.add(menuPanel, BorderLayout.CENTER);
        add(panel);
    }

    private JButton crearBoton(String texto, Color color, java.awt.event.ActionListener accion) {
        JButton btn = new JButton(texto);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setPreferredSize(new Dimension(220, 80));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorderPainted(false);
        btn.addActionListener(accion);
        return btn;
    }
}