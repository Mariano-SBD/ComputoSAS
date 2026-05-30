package org.example.dao;

import org.example.database.ConexionBD;
import org.example.modelos.DetalleVenta;
import org.example.modelos.Venta;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VentaDAO {

    public void guardar(Venta v) {
        String sql = "INSERT INTO ventas (folio, fecha_venta, hora_venta, estatus_venta, " +
                "subtotal_sin_iva, total_con_iva, metodo_pago, id_cliente) " +
                "VALUES (?,?,?,?,?,?,?,?) RETURNING id_venta";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, v.getFolio());
            ps.setDate(2, Date.valueOf(v.getFechaVenta()));
            ps.setTime(3, Time.valueOf(v.getHoraVenta()));
            ps.setString(4, v.getEstatusVenta());
            ps.setDouble(5, v.getSubtotalSinIVA());
            ps.setDouble(6, v.getTotalConIVA());
            ps.setString(7, v.getMetodoPago());
            ps.setInt(8, v.getIdCliente());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int idVenta = rs.getInt("id_venta");
                v.setIdVenta(idVenta);
                guardarDetalles(con, idVenta, v.getDetalles());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void guardarDetalles(Connection con, int idVenta, List<DetalleVenta> detalles) {
        String sql = "INSERT INTO detalle_ventas (id_venta, id_producto, cantidad, precio_unitario, subtotal) VALUES (?,?,?,?,?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            for (DetalleVenta d : detalles) {
                ps.setInt(1, idVenta);
                ps.setInt(2, d.getIdProducto());
                ps.setInt(3, d.getCantidad());
                ps.setDouble(4, d.getPrecioUnitario());
                ps.setDouble(5, d.getSubtotal());
                ps.addBatch();
            }
            ps.executeBatch();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Venta> obtenerTodas() {
        List<Venta> lista = new ArrayList<>();
        String sql = "SELECT * FROM ventas ORDER BY fecha_venta DESC";
        try (Connection con = ConexionBD.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public List<Venta> obtenerPendientes() {
        List<Venta> lista = new ArrayList<>();
        String sql = "SELECT * FROM ventas WHERE estatus_venta='PENDIENTE'";
        try (Connection con = ConexionBD.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public Venta buscarPorFolio(String folio) {
        String sql = "SELECT * FROM ventas WHERE folio=?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, folio);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapear(rs);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void actualizarEstatus(int idVenta, String estatus) {
        String sql = "UPDATE ventas SET estatus_venta=? WHERE id_venta=?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, estatus);
            ps.setInt(2, idVenta);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private Venta mapear(ResultSet rs) throws SQLException {
        return new Venta(
                rs.getInt("id_venta"),
                rs.getString("folio"),
                rs.getDate("fecha_venta").toLocalDate(),
                rs.getTime("hora_venta").toLocalTime(),
                rs.getString("estatus_venta"),
                rs.getDouble("subtotal_sin_iva"),
                rs.getDouble("total_con_iva"),
                rs.getString("metodo_pago"),
                rs.getInt("id_cliente")
        );
    }
}