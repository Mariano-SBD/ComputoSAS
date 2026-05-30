package org.example.gui;

import org.example.dao.ClienteDAO;
import org.example.dao.ProductoDAO;
import org.example.dao.VentaDAO;
import org.example.modelos.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class VentaFrame extends JFrame {

    private ProductoDAO productoDAO = new ProductoDAO();
    private ClienteDAO clienteDAO = new ClienteDAO();
    private VentaDAO ventaDAO = new VentaDAO();

    private JTextField txtNombreCliente, txtDireccion, txtTelefono, txtCorreo;
    private JComboBox<String> cmbProductos, cmbMetodoPago;
    private JTextField txtCantidad;
    private JTable tablaCarrito;
    private DefaultTableModel modeloCarrito;
    private JLabel lblTotal;

    private List<Producto> productosDisponibles;
    private List<DetalleVenta> carrito = new ArrayList<>();
    private Usuario usuarioActual;

    public VentaFrame(Usuario usuario) {
        this.usuarioActual = usuario;
        setTitle("Nueva Venta");
        setSize(900, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel cliente
        JPanel panelCliente = new JPanel(new GridLayout(4, 2, 5, 5));
        panelCliente.setBorder(BorderFactory.createTitledBorder("Datos del Cliente"));
        txtNombreCliente = new JTextField();
        txtDireccion = new JTextField();
        txtTelefono = new JTextField();
        txtCorreo = new JTextField();
        panelCliente.add(new JLabel("Nombre:")); panelCliente.add(txtNombreCliente);
        panelCliente.add(new JLabel("Dirección:")); panelCliente.add(txtDireccion);
        panelCliente.add(new JLabel("Teléfono:")); panelCliente.add(txtTelefono);
        panelCliente.add(new JLabel("Correo:")); panelCliente.add(txtCorreo);

        // Panel productos
        JPanel panelProductos = new JPanel(new FlowLayout());
        panelProductos.setBorder(BorderFactory.createTitledBorder("Agregar Productos"));
        productosDisponibles = productoDAO.obtenerTodos();
        String[] nombresProductos = productosDisponibles.stream()
                .map(p -> p.getNombre() + " ($" + p.getPrecioVenta() + ") Stock: " + p.getCantidadActual())
                .toArray(String[]::new);
        cmbProductos = new JComboBox<>(nombresProductos);
        txtCantidad = new JTextField("1", 5);
        JButton btnAgregar = new JButton("Agregar al carrito");
        btnAgregar.setBackground(new Color(0, 180, 100));
        btnAgregar.setForeground(Color.WHITE);
        panelProductos.add(new JLabel("Producto:"));
        panelProductos.add(cmbProductos);
        panelProductos.add(new JLabel("Cantidad:"));
        panelProductos.add(txtCantidad);
        panelProductos.add(btnAgregar);

        // Tabla carrito
        String[] cols = {"Producto", "Cantidad", "Precio Unit.", "Subtotal"};
        modeloCarrito = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tablaCarrito = new JTable(modeloCarrito);
        tablaCarrito.getTableHeader().setBackground(new Color(0, 150, 200));
        tablaCarrito.getTableHeader().setForeground(Color.WHITE);

        // Panel inferior
        JPanel panelInferior = new JPanel(new BorderLayout());
        lblTotal = new JLabel("Total: $0.00", SwingConstants.RIGHT);
        lblTotal.setFont(new Font("Arial", Font.BOLD, 18));

        JPanel panelPago = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        cmbMetodoPago = new JComboBox<>(new String[]{"Efectivo", "Tarjeta Débito", "Tarjeta Crédito"});
        JButton btnVender = new JButton("PROCESAR VENTA");
        btnVender.setBackground(new Color(0, 100, 200));
        btnVender.setForeground(Color.WHITE);
        btnVender.setFont(new Font("Arial", Font.BOLD, 14));
        panelPago.add(new JLabel("Método de pago:"));
        panelPago.add(cmbMetodoPago);
        panelPago.add(btnVender);

        panelInferior.add(lblTotal, BorderLayout.NORTH);
        panelInferior.add(panelPago, BorderLayout.SOUTH);

        // Ensamblar
        JPanel panelSuperior = new JPanel(new GridLayout(2, 1, 5, 5));
        panelSuperior.add(panelCliente);
        panelSuperior.add(panelProductos);

        panel.add(panelSuperior, BorderLayout.NORTH);
        panel.add(new JScrollPane(tablaCarrito), BorderLayout.CENTER);
        panel.add(panelInferior, BorderLayout.SOUTH);
        add(panel);

        // Acciones
        btnAgregar.addActionListener(e -> agregarAlCarrito());
        btnVender.addActionListener(e -> procesarVenta());
    }

    private void agregarAlCarrito() {
        int idx = cmbProductos.getSelectedIndex();
        if (idx < 0) return;
        Producto p = productosDisponibles.get(idx);
        int cantidad;
        try {
            cantidad = Integer.parseInt(txtCantidad.getText().trim());
            if (cantidad <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Cantidad inválida");
            return;
        }
        double subtotal = p.getPrecioVenta() * cantidad;
        DetalleVenta d = new DetalleVenta(0, 0, p.getIdProducto(), cantidad, p.getPrecioVenta(), subtotal);
        carrito.add(d);
        modeloCarrito.addRow(new Object[]{p.getNombre(), cantidad, "$" + p.getPrecioVenta(), "$" + subtotal});
        actualizarTotal();
    }

    private void actualizarTotal() {
        double total = carrito.stream().mapToDouble(DetalleVenta::getSubtotal).sum();
        lblTotal.setText(String.format("Total con IVA: $%.2f", total * 1.19));
    }

    private void procesarVenta() {
        if (carrito.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Agrega productos al carrito");
            return;
        }
        if (txtNombreCliente.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingresa los datos del cliente");
            return;
        }

        // Guardar cliente
        Cliente cliente = new Cliente();
        cliente.setNombre(txtNombreCliente.getText());
        cliente.setDireccion(txtDireccion.getText());
        cliente.setTelefono(txtTelefono.getText());
        cliente.setCorreoElectronico(txtCorreo.getText());
        clienteDAO.guardar(cliente);

        // Verificar stock
        boolean hayPendiente = false;
        for (DetalleVenta d : carrito) {
            Producto p = productoDAO.buscarPorId(d.getIdProducto());
            if (p.getCantidadActual() < d.getCantidad()) {
                hayPendiente = true;
                break;
            }
        }

        double subtotal = carrito.stream().mapToDouble(DetalleVenta::getSubtotal).sum();
        double total = subtotal * 1.19;
        String folio = "VTA-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        String estatus = hayPendiente ? "PENDIENTE" : "ENTREGADA";

        // Obtener último cliente guardado
        List<Cliente> clientes = clienteDAO.obtenerTodos();
        int idCliente = clientes.get(clientes.size() - 1).getIdCliente();

        Venta venta = new Venta(0, folio, LocalDate.now(), LocalTime.now(),
                estatus, subtotal, total,
                (String) cmbMetodoPago.getSelectedItem(), idCliente);
        venta.setDetalles(carrito);
        ventaDAO.guardar(venta);

        // Actualizar stock si es entregada
        if (!hayPendiente) {
            for (DetalleVenta d : carrito) {
                Producto p = productoDAO.buscarPorId(d.getIdProducto());
                productoDAO.actualizarStock(p.getIdProducto(),
                        p.getCantidadActual() - d.getCantidad());
            }
        }

        JOptionPane.showMessageDialog(this,
                "✅ Venta procesada!\n" +
                        "Folio: " + folio + "\n" +
                        "Estado: " + estatus + "\n" +
                        "Total: $" + String.format("%.2f", total),
                "Venta exitosa", JOptionPane.INFORMATION_MESSAGE);

        dispose();
    }
}