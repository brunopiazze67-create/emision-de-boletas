package Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ConexionBD {
    public static void main(String[] args) {

        String url = "jdbc:sqlserver://localhost:1433;databaseName=SnackRestaurantTesita;encrypt=false;trustServerCertificate=true;";
        String usuario = System.getenv("DB_USER");       
        String contraseña = System.getenv("DB_PASSWORD");  
        
        try {
          
            Connection conn = DriverManager.getConnection(url, usuario, contraseña);
            System.out.println("¡Conexión exitosa!");

            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT name FROM sys.tables;");
            while (rs.next()) {
                System.out.println("Tabla: " + rs.getString("name"));
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}