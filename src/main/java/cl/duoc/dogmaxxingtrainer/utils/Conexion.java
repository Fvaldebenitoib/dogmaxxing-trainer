package cl.duoc.dogmaxxingtrainer.utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    private Connection cone;


    public Conexion() {
        try {
            String url = "jdbc:mysql://localhost:3306/dogmaxxing_trainer";
            String usuario = "root";
            String password = "";

            cone = DriverManager.getConnection(url,usuario,password);
        } catch (Exception ex) {
            System.err.println( ex.getMessage() );
        }
    }

    public Connection getCone() {
        return cone;
    }
}
