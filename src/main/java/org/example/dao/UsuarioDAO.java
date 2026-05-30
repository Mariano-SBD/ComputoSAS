package org.example.dao;

import org.example.database.ConexionBD;
import org.example.modelos.Usuario;

import java.sql.*;

public class UsuarioDAO {

    public Usuario login(String usuario, String contrasena) {
        String sql = "SELECT * FROM usuarios WHERE usuario=? AND contrasena=?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, usuario);
            ps.setString(2, contrasena);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Usuario(
                        rs.getInt("id_usuario"),
                        rs.getString("nombre"),
                        rs.getString("usuario"),
                        rs.getString("contrasena"),
                        rs.getString("rol")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}