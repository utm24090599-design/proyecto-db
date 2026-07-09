package org.example.database;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    public static final String URL = "jdbc:mysql://26.251.48.193:3306/integradora";
    public static final String USER = "root";
    public static final String CLAVE = "";
    public Connection con = null;

    public Connection getConexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.con = DriverManager.getConnection(URL, USER, CLAVE);
            System.out.println("integradora ha sido dropeada");
        } catch (Exception e) {
            System.out.println("Error de conexion: " + e.getMessage());
        }
        return this.con;
    }
}
