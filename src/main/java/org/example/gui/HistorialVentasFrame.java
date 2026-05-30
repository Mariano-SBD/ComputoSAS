package org.example.gui;

import org.example.dao.VentaDAO;
import org.example.modelos.Venta;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class HistorialVentasFrame extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    private VentaDAO dao = new VentaDAO();

    public HistorialVentasFrame() {
        setTitle("Historial de Ventas");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        String[] columnas = {"ID", "Folio", "Fecha", "Hora", "Cliente ID", "Método Pago", "Subtotal", "Total", "Estado"};
        modelo = new DefaultTableModel(columnas, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modelo);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getTableHeader().setBackground(new Color(0, 150, 200));
        tabla.getTableHeader().setForeground(Color.WHITE);

        JButton btnRefrescar = new JButton("Refrescar");
        btnRefrescar.setBackground(new Color(0, 150, 200));
        btnRefrescar.setForeground(Color.WHITE);

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnRefrescar);

        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        cargarDatos();

        btnRefrescar.addActionListener(e -> cargarDatos());
    }

    private void cargarDatos() {
        modelo.setRowCount(0);
        List<Venta> lista = dao.obtenerTodas();
        for (Venta v : lista) {
            modelo.addRow(new Object[]{
                    v.getIdVenta(), v.getFolio(), v.getFechaVenta(),
                    v.getHoraVenta(), v.getIdCliente(), v.getMetodoPago(),
                    "$" + v.getSubtotalSinIVA(), "$" + v.getTotalConIVA(),
                    v.getEstatusVenta()
            });
        }
    }
}