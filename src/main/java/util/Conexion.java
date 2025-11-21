package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * autor: Jair Patiño
 * fecha: 21/11/2025
 */
public class Conexion {

    // Configuración para la BBDD 'siscompraventa'
    private static String url = "jdbc:mysql://localhost:3306/siscompraventa?serverTimezone=UTC";
    private static String username = "root";
    private static String password = "";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return DriverManager.getConnection(url, username, password);
    }
}