package com.passioncolombia.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL =
            "jdbc:mysql://localhost:3306/passion_colombia";

    private static final String USUARIO = "root";
    private static final String CLAVE = "Madremivida2793";

   public static Connection obtenerConexion() throws SQLException {
    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
    } catch (ClassNotFoundException e) {
        throw new SQLException("No se encontró el controlador JDBC de MySQL.", e);
    }

    return DriverManager.getConnection(URL, USUARIO, CLAVE);
}
}