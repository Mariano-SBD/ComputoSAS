package org.example.database;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {

    private static final String URL =
            "jdbc:postgresql://ep-bitter-mode-ac4jziww-pooler.sa-east-1.aws.neon.tech/neondb?sslmode=require&channel_binding=require";

    private static final String USER = "neondb_owner";

    private static final String PASSWORD = "Computo2026";

    public static Connection conectar() {
        Connection conexion = null;
        try {
            conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Conexión exitosa a Neon");
        } catch (Exception e) {
            System.out.println("❌ Error de conexión");
            e.printStackTrace();
        }
        return conexion;
    }
}