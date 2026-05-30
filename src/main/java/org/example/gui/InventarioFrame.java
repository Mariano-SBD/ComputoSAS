package org.example.gui;

import org.example.dao.ProductoDAO;
import org.example.modelos.Producto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class InventarioFrame extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    private ProductoDAO dao = new ProductoDAO();

    public InventarioFrame() {
        setTitle("Control de Inventario");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        String[] columnas = {"ID", "Nombre", "Tipo", "Fabricante", "Precio", "Stock", "Mínimo", "Estado"};
        modelo = new DefaultTableModel(columnas, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modelo);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getTableHeader().setBackground(new Color(0, 150, 200));
        tabla.getTableHeader().setForeground(Color.WHITE);

        JButton btnAgregar = new JButton("Agregar Producto");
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
                JOptionPane.showMessageDialog(this, "Selecciona un producto");
                return;
            }
            int id = (int) modelo.getValueAt(fila, 0);
            Producto p = dao.buscarPorId(id);
            mostrarFormulario(p);
        });
        btnEliminar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(this, "Selecciona un producto");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(this,
                    "¿Eliminar este producto?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                int id = (int) modelo.getValueAt(fila, 0);
                dao.eliminar(id);
                cargarDatos();
            }
        });
    }

    private void cargarDatos() {
        modelo.setRowCount(0);
        List<Producto> lista = dao.obtenerTodos();
        for (Producto p : lista) {
            String estado = p.getCantidadActual() <= p.getCantidadMinima() ? "⚠️ Stock bajo" : "✅ OK";
            modelo.addRow(new Object[]{
                    p.getIdProducto(), p.getNombre(), p.getTipoProducto(),
                    p.getFabricante(), "$" + p.getPrecioVenta(),
                    p.getCantidadActual(), p.getCantidadMinima(), estado
            });
        }
    }

    private void mostrarFormulario(Producto producto) {
        JTextField txtNombre = new JTextField(producto != null ? producto.getNombre() : "");
        JTextField txtTipo = new JTextField(producto != null ? producto.getTipoProducto() : "");
        JTextField txtFabricante = new JTextField(producto != null ? producto.getFabricante() : "");
        JTextField txtPrecio = new JTextField(producto != null ? String.valueOf(producto.getPrecioVenta()) : "");
        JTextField txtStock = new JTextField(producto != null ? String.valueOf(producto.getCantidadActual()) : "");
        JTextField txtMinimo = new JTextField(producto != null ? String.valueOf(producto.getCantidadMinima()) : "");
        JTextField txtSerie = new JTextField(producto != null ? producto.getNumeroSerie() : "");
        JTextField txtPais = new JTextField(producto != null ? producto.getPaisProcedencia() : "");

        JPanel form = new JPanel(new GridLayout(8, 2, 5, 5));
        form.add(new JLabel("Nombre:")); form.add(txtNombre);
        form.add(new JLabel("Tipo:")); form.add(txtTipo);
        form.add(new JLabel("Fabricante:")); form.add(txtFabricante);
        form.add(new JLabel("Precio:")); form.add(txtPrecio);
        form.add(new JLabel("Stock actual:")); form.add(txtStock);
        form.add(new JLabel("Stock mínimo:")); form.add(txtMinimo);
        form.add(new JLabel("Número de serie:")); form.add(txtSerie);
        form.add(new JLabel("País de origen:")); form.add(txtPais);

        int result = JOptionPane.showConfirmDialog(this, form,
                producto != null ? "Editar Producto" : "Nuevo Producto",
                JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            try {
                Producto p = producto != null ? producto : new Producto();
                p.setNombre(txtNombre.getText());
                p.setTipoProducto(txtTipo.getText());
                p.setFabricante(txtFabricante.getText());
                p.setPrecioVenta(Double.parseDouble(txtPrecio.getText()));
                p.setCantidadActual(Integer.parseInt(txtStock.getText()));
                p.setCantidadMinima(Integer.parseInt(txtMinimo.getText()));
                p.setNumeroSerie(txtSerie.getText());
                p.setPaisProcedencia(txtPais.getText());

                if (producto != null) {
                    dao.actualizar(p);
                } else {
                    dao.guardar(p);
                }
                cargarDatos();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Precio y stock deben ser números", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}