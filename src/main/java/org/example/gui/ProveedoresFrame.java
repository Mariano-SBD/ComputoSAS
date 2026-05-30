package org.example.gui;

import org.example.dao.ProveedorDAO;
import org.example.modelos.Proveedor;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ProveedoresFrame extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    private ProveedorDAO dao = new ProveedorDAO();

    public ProveedoresFrame() {
        setTitle("Gestión de Proveedores");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        String[] columnas = {"ID", "Razón Social", "Dirección", "Teléfono", "Correo"};
        modelo = new DefaultTableModel(columnas, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modelo);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getTableHeader().setBackground(new Color(0, 150, 200));
        tabla.getTableHeader().setForeground(Color.WHITE);

        JButton btnAgregar = new JButton("Agregar");
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");

        btnAgregar.setBackground(new Color(0, 180, 100));
        btnAgregar.setForeground(Color.WHITE);
        btnEditar.setBackground(new Color(200, 150, 0));
        btnEditar.setForeground(Color.WHITE);
        btnEliminar.setBackground(new Color(200, 50, 50));
        btnEliminar.setForeground(Color.WHITE);

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnAgregar);
        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);

        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        cargarDatos();

        btnAgregar.addActionListener(e -> mostrarFormulario(null));
        btnEditar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(this, "Selecciona un proveedor");
                return;
            }
            int id = (int) modelo.getValueAt(fila, 0);
            Proveedor p = dao.obtenerTodos().stream()
                    .filter(x -> x.getIdProveedor() == id)
                    .findFirst().orElse(null);
            mostrarFormulario(p);
        });
        btnEliminar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(this, "Selecciona un proveedor");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(this,
                    "¿Eliminar este proveedor?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                int id = (int) modelo.getValueAt(fila, 0);
                dao.eliminar(id);
                cargarDatos();
            }
        });
    }

    private void cargarDatos() {
        modelo.setRowCount(0);
        List<Proveedor> lista = dao.obtenerTodos();
        for (Proveedor p : lista) {
            modelo.addRow(new Object[]{
                    p.getIdProveedor(), p.getRazonSocial(), p.getDireccion(),
                    p.getTelefono(), p.getCorreoElectronico()
            });
        }
    }

    private void mostrarFormulario(Proveedor proveedor) {
        JTextField txtRazon = new JTextField(proveedor != null ? proveedor.getRazonSocial() : "");
        JTextField txtDireccion = new JTextField(proveedor != null ? proveedor.getDireccion() : "");
        JTextField txtTelefono = new JTextField(proveedor != null ? proveedor.getTelefono() : "");
        JTextField txtCorreo = new JTextField(proveedor != null ? proveedor.getCorreoElectronico() : "");

        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        form.add(new JLabel("Razón Social:")); form.add(txtRazon);
        form.add(new JLabel("Dirección:")); form.add(txtDireccion);
        form.add(new JLabel("Teléfono:")); form.add(txtTelefono);
        form.add(new JLabel("Correo:")); form.add(txtCorreo);

        int result = JOptionPane.showConfirmDialog(this, form,
                proveedor != null ? "Editar Proveedor" : "Nuevo Proveedor",
                JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            Proveedor p = proveedor != null ? proveedor : new Proveedor();
            p.setRazonSocial(txtRazon.getText());
            p.setDireccion(txtDireccion.getText());
            p.setTelefono(txtTelefono.getText());
            p.setCorreoElectronico(txtCorreo.getText());

            if (proveedor != null) {
                dao.actualizar(p);
            } else {
                dao.guardar(p);
            }
            cargarDatos();
        }
    }
}