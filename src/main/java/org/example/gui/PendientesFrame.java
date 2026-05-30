package org.example.gui;

import org.example.dao.ProductoDAO;
import org.example.dao.VentaDAO;
import org.example.modelos.Venta;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PendientesFrame extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    private VentaDAO ventaDAO = new VentaDAO();
    private ProductoDAO productoDAO = new ProductoDAO();

    public PendientesFrame() {
        setTitle("Ventas Pendientes");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        String[] columnas = {"ID", "Folio", "Fecha", "Cliente ID", "Total", "Estado"};
        modelo = new DefaultTableModel(columnas, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modelo);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getTableHeader().setBackground(new Color(200, 150, 0));
        tabla.getTableHeader().setForeground(Color.WHITE);

        JButton btnEntregar = new JButton("Marcar como Entregada");
        JButton btnRefrescar = new JButton("Refrescar");

        btnEntregar.setBackground(new Color(0, 180, 100));
        btnEntregar.setForeground(Color.WHITE);
        btnRefrescar.setBackground(new Color(0, 150, 200));
        btnRefrescar.setForeground(Color.WHITE);

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnEntregar);
        panelBotones.add(btnRefrescar);

        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        cargarDatos();

        btnRefrescar.addActionListener(e -> cargarDatos());

        btnEntregar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(this, "Selecciona una venta");
                return;
            }
            int id = (int) modelo.getValueAt(fila, 0);
            int confirm = JOptionPane.showConfirmDialog(this,
                    "¿Marcar esta venta como entregada?", "Confirmar",
                    JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                ventaDAO.actualizarEstatus(id, "ENTREGADA");
                JOptionPane.showMessageDialog(this,
                        "✅ Venta marcada como entregada");
                cargarDatos();
            }
        });
    }

    private void cargarDatos() {
        modelo.setRowCount(0);
        List<Venta> lista = ventaDAO.obtenerPendientes();
        for (Venta v : lista) {
            modelo.addRow(new Object[]{
                    v.getIdVenta(), v.getFolio(), v.getFechaVenta(),
                    v.getIdCliente(), "$" + v.getTotalConIVA(), v.getEstatusVenta()
            });
        }
    }
}