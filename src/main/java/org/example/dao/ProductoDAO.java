package org.example.dao;

import org.example.database.ConexionBD;
import org.example.modelos.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    public List<Producto> obtenerTodos() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM productos";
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

    public Producto buscarPorId(int id) {
        String sql = "SELECT * FROM productos WHERE id_producto=?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapear(rs);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void guardar(Producto p) {
        String sql = "INSERT INTO productos (nombre, numero_serie, descripcion, precio_venta, " +
                "cantidad_actual, cantidad_minima, es_bajo_pedido, pais_procedencia, " +
                "fabricante, peso_gramos, largo, ancho, profundidad, " +
                "duracion_garantia_dias, tipo_producto, ruta_imagen, id_proveedor) " +
                "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getNumeroSerie());
            ps.setString(3, p.getDescripcion());
            ps.setDouble(4, p.getPrecioVenta());
            ps.setInt(5, p.getCantidadActual());
            ps.setInt(6, p.getCantidadMinima());
            ps.setBoolean(7, p.isEsBajoPedido());
            ps.setString(8, p.getPaisProcedencia());
            ps.setString(9, p.getFabricante());
            ps.setDouble(10, p.getPesoGramos());
            ps.setDouble(11, p.getLargo());
            ps.setDouble(12, p.getAncho());
            ps.setDouble(13, p.getProfundidad());
            ps.setInt(14, p.getDuracionGarantiaDias());
            ps.setString(15, p.getTipoProducto());
            ps.setString(16, p.getRutaImagen());
            ps.setInt(17, p.getIdProveedor());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void actualizar(Producto p) {
        String sql = "UPDATE productos SET nombre=?, precio_venta=?, cantidad_actual=?, " +
                "cantidad_minima=?, es_bajo_pedido=?, descripcion=?, " +
                "fabricante=?, tipo_producto=? WHERE id_producto=?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecioVenta());
            ps.setInt(3, p.getCantidadActual());
            ps.setInt(4, p.getCantidadMinima());
            ps.setBoolean(5, p.isEsBajoPedido());
            ps.setString(6, p.getDescripcion());
            ps.setString(7, p.getFabricante());
            ps.setString(8, p.getTipoProducto());
            ps.setInt(9, p.getIdProducto());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM productos WHERE id_producto=?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void actualizarStock(int idProducto, int nuevaCantidad) {
        String sql = "UPDATE productos SET cantidad_actual=? WHERE id_producto=?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, nuevaCantidad);
            ps.setInt(2, idProducto);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private Producto mapear(ResultSet rs) throws SQLException {
        return new Producto(
                rs.getInt("id_producto"),
                rs.getString("nombre"),
                rs.getString("numero_serie"),
                rs.getString("descripcion"),
                rs.getDouble("precio_venta"),
                rs.getInt("cantidad_actual"),
                rs.getInt("cantidad_minima"),
                rs.getBoolean("es_bajo_pedido"),
                rs.getString("pais_procedencia"),
                rs.getString("fabricante"),
                rs.getDouble("peso_gramos"),
                rs.getDouble("largo"),
                rs.getDouble("ancho"),
                rs.getDouble("profundidad"),
                rs.getInt("duracion_garantia_dias"),
                rs.getString("tipo_producto"),
                rs.getString("ruta_imagen"),
                rs.getInt("id_proveedor")
        );
    }
}