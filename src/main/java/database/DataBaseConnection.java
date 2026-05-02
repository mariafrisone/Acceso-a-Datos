package database;

import java.sql.*;

public class DataBaseConnection {

    private static final String URL = "jdbc:postgresql://localhost:5432/evaluacion_continua";
    private static final String USER = "postgres";
    private static final String PASSWORD = "1234";

    public static Connection conectar (){
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.out.println("Error en el SQL: " + e.getMessage());
        }
        return connection;
    }
}
