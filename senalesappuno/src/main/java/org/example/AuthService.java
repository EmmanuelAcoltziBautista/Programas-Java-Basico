package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthService {

    // --- CONFIGURACIÓN DE LA BASE DE DATOS SUPABASE ---
    // ¡VERIFICA QUE ESTOS VALORES COINCIDAN EXACTAMENTE CON LOS DE TU PROYECTO SUPABASE!
    // ESTA ES LA LÍNEA QUE DEBES ASEGURARTE QUE EMPIECE CON "jdbc:postgresql://"
    private static final String DB_URL = "jdbc:postgresql://db.jdauoxdixnrxxyorulxl.supabase.co:5432/postgres?sslmode=require";
    private static final String DB_USER = "postgres";
    private static final String DB_PASSWORD = "1234"; // ¡CAMBIA ESTO A TU CONTRASEÑA REAL DE SUPABASE!

    public static boolean validarUsuario(String username, String password) {
        String sql = "SELECT 1 FROM public.usuarios WHERE username = ? AND password = crypt(?, password)";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.err.println("Error de conexión o consulta SQL en AuthService.validarUsuario:");
            System.err.println("SQL State: " + e.getSQLState());
            System.err.println("Error Code: " + e.getErrorCode());
            e.printStackTrace();
            return false;
        }
    }
}