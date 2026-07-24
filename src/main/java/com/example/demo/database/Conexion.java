package com.example.demo.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/workinx?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    private static boolean inicializado = false;

    public static Connection conectar() throws SQLException {
        Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
        if (!inicializado) {
            inicializado = true;
            inicializarTablas(conn);
        }
        return conn;
    }

    private static void inicializarTablas(Connection conn) {
        String sql = "CREATE TABLE IF NOT EXISTS vacantes (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "empresa_id INT NOT NULL," +
                "titulo VARCHAR(150) NOT NULL," +
                "descripcion TEXT NOT NULL," +
                "ubicacion VARCHAR(150)," +
                "salario VARCHAR(100)," +
                "tipo_contrato VARCHAR(50)," +
                "fecha_publicacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                "estado VARCHAR(50) DEFAULT 'abierta'," +
                "FOREIGN KEY (empresa_id) REFERENCES empresas(id) ON DELETE CASCADE" +
                ") ENGINE=InnoDB;";
        try (java.sql.Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.err.println("Error al inicializar la tabla vacantes: " + e.getMessage());
        }
    }
}