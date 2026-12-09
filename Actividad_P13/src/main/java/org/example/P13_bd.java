package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class P13_bd {

    public static void main(String[] args) {
        // Crea o abre 'ejemplo_simple.db' en la raíz del proyecto Maven
        String url = "jdbc:sqlite:ejemplo_simple.db";
        String sqlCrearTabla = "CREATE TABLE IF NOT EXISTS datos ("
                + "numero INTEGER, "
                + "texto TEXT, "
                + "cantidad INTEGER, "
                + "valor INTEGER, "
                + "personas TEXT, "
                + "grupo TEXT"
                + ")";

        String sqlInsertar = "INSERT INTO datos (numero, texto, cantidad, valor, personas, grupo) VALUES (?, ?, ?, ?, ?, ?)";
        String sqlLeer = "SELECT numero, texto, cantidad, valor, personas, grupo FROM datos";

        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {

            // 1. Crear tabla si aún no existe
            stmt.execute(sqlCrearTabla);

            // 2. Datos a insertar
            int numero = 100;
            String texto = "Registro desde IntelliJ + Maven";
            int cantidad = 50;
            int valor = 45;
            String personas = "Flor e Ivan";
            String grupo = "Grupo A";

            try (PreparedStatement pstmt = conn.prepareStatement(sqlInsertar)) {
                pstmt.setInt(1, numero);
                pstmt.setString(2, texto);
                pstmt.setInt(3, cantidad);
                pstmt.setInt(4, valor);
                pstmt.setString(5, personas);
                pstmt.setString(6, grupo);

                // FALTABA ESTA LÍNEA: ejecuta el INSERT en la base de datos
                pstmt.executeUpdate();
            }

            // 3. Consultar lo guardado
            try (ResultSet rs = stmt.executeQuery(sqlLeer)) {
                while (rs.next()) {
                    System.out.println("Número: " + rs.getInt("numero")
                            + " | Texto: " + rs.getString("texto")
                            + " | Cantidad: " + rs.getInt("cantidad")
                            + " | Valor: " + rs.getInt("valor")
                            + " | Personas: " + rs.getString("personas")
                            + " | Grupo: " + rs.getString("grupo"));
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al trabajar con SQLite: " + e.getMessage());
        }
    }
}
