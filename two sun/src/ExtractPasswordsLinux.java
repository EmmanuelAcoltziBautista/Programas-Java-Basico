import java.sql.*;

public class ExtractPasswordsLinux {
    public static void main(String[] args) {
        try {
            // Ruta al archivo Login Data en Linux (esto puede variar según tu perfil de usuario)
            String path = "/home/linuxlite/.config/google-chrome/Default/Login Data";
            
            // Establecer la conexión con la base de datos SQLite
            String url = "jdbc:sqlite:" + path;
            Connection conn = DriverManager.getConnection(url);
            
            Statement stmt = conn.createStatement();
            String sql = "SELECT origin_url, username_value, password_value FROM logins";
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                String origin = rs.getString("origin_url");
                String username = rs.getString("username_value");
                byte[] password = rs.getBytes("password_value");
                
                // Mostrar las contraseñas cifradas
                System.out.println("URL: " + origin);
                System.out.println("Username: " + username);
                System.out.println("Password (cifrado): " + new String(password));
            }
            
            rs.close();
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
