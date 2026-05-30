package org.example.gui;

import org.example.dao.ClienteDAO;
import org.example.modelos.Cliente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ClientesFrame extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    private ClienteDAO dao = new ClienteDAO();

    public ClientesFrame() {
        setTitle("Gestión de Clientes");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Tabla
        String[] columnas = {"ID", "Nombre", "Dirección", "Teléfono", "Correo"};
        modelo = new DefaultTableModel(columnas, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modelo);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getTableHeader().setBackground(new Color(0, 150, 200));
        tabla.getTableHeader().setForeground(Color.WHITE);

        // Botones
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

        // Acciones
        btnAgregar.addActionListener(e -> mostrarFormulario(null));
        btnEditar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(this, "Selecciona un cliente");
                return;
            }
            int id = (int) modelo.getValueAt(fila, 0);
            Cliente c = dao.buscarPorId(id);
            mostrarFormulario(c);
        });
        btnEliminar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(this, "Selecciona un cliente");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(this,
                    "¿Eliminar este cliente?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                int id = (int) modelo.getValueAt(fila, 0);
                dao.eliminar(id);
                cargarDatos();
            }
        });
    }

    private void cargarDatos() {
        modelo.setRowCount(0);
        List<Cliente> lista = dao.obtenerTodos();
        for (Cliente c : lista) {
            modelo.addRow(new Object[]{
                    c.getIdCliente(), c.getNombre(), c.getDireccion(),
                    c.getTelefono(), c.getCorreoElectronico()
            });
        }
    }

    private void mostrarFormulario(Cliente cliente) {
        JTextField txtNombre = new JTextField(cliente != null ? cliente.getNombre() : "");
        JTextField txtDireccion = new JTextField(cliente != null ? cliente.getDireccion() : "");
        JTextField txtTelefono = new JTextField(cliente != null ? cliente.getTelefono() : "");
        JTextField txtCorreo = new JTextField(cliente != null ? cliente.getCorreoElectronico() : "");

        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        form.add(new JLabel("Nombre:")); form.add(txtNombre);
        form.add(new JLabel("Dirección:")); form.add(txtDireccion);
        form.add(new JLabel("Teléfono:")); form.add(txtTelefono);
        form.add(new JLabel("Correo:")); form.add(txtCorreo);

        int result = JOptionPane.showConfirmDialog(this, form,
                cliente != null ? "Editar Cliente" : "Nuevo Cliente",
                JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            Cliente c = cliente != null ? cliente : new Cliente();
            c.setNombre(txtNombre.getText());
            c.setDireccion(txtDireccion.getText());
            c.setTelefono(txtTelefono.getText());
            c.setCorreoElectronico(txtCorreo.getText());

            if (cliente != null) {
                dao.actualizar(c);
            } else {
                dao.guardar(c);
            }
            cargarDatos();
        }
    }
}