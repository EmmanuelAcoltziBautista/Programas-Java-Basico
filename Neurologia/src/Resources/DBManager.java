package Resources;

import ventana.*;
import java.sql.*;

public class DBManager {
    static String DATABASE="bioritmo";
     static String URL = "jdbc:mysql://localhost:3306/"+DATABASE;
     static String USER = "Emmanuel";
     static String PASSWORD = "123"; // pon tu contraseña aquí si tienes

    public static String obtenerResultadoDesdeBD(String opcion) {
    String resultado = "No hay resultados disponibles para: " + opcion;
    try  {
        Connection conn;
        conn = DriverManager.getConnection(URL,USER,PASSWORD);
        String query = "SELECT resultado FROM resultados WHERE opcion = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, opcion);
            ResultSet rs = stmt.executeQuery();

            // Guardar todos los resultados posibles
            java.util.List<String> resultados = new java.util.ArrayList<>();
            while (rs.next()) {
                resultados.add(rs.getString("resultado"));
            }

            // Elegir uno al azar si hay
            if (!resultados.isEmpty()) {
                int index = (int) (Math.random() * resultados.size());
                resultado = resultados.get(index);
            }
        }
    } catch (SQLException e) {
        resultado = "Error de conexión: " + e.getMessage();
    }
    return resultado;
}
}
