package org.example.refuerzo_tema;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/PracticaExamen",
                "postgres",
                "123456"
        );
    }
}