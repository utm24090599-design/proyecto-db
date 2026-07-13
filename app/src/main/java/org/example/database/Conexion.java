package org.example.database;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    public static final String URL = "jdbc:mysql://172.31.128.1:3306/integradora";
    public static final String USER = "root";
    public static final String CLAVE = "";

    public static Connection getConexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, CLAVE);
        } catch (Exception e) {
            throw new RuntimeException("Error de conexión a la base de datos: " + e.getMessage(), e);
        }
    }
}
