package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class P14_bd_captura {

    public static void main(String[] args) {
        String url = "jdbc:sqlite:catalogo_juegos.db";

        String sqlCrearTabla = "CREATE TABLE IF NOT EXISTS juegos ("
                + "codigo INTEGER, "
                + "titulo TEXT, "
                + "anio INTEGER, "
                + "puntuacion INTEGER, "
                + "plataforma TEXT, "
                + "categoria TEXT"
                + ")";

        String sqlInsertar = "INSERT INTO juegos (codigo, titulo, anio, puntuacion, plataforma, categoria) VALUES (?, ?, ?, ?, ?, ?)";
        String sqlLeer = "SELECT codigo, titulo, anio, puntuacion, plataforma, categoria FROM juegos";

        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement();
             Scanner sc = new Scanner(System.in)) {

            stmt.execute(sqlCrearTabla);

            System.out.println("=== Nuevo registro en la tabla 'juegos' ===");

            System.out.print("Ingresa el codigo del juego (ej. 101): ");
            int codigo = leerEntero(sc);

            System.out.print("Ingresa el titulo (ej. Chrono Trigger): ");
            String titulo = sc.nextLine().trim();

            System.out.print("Ingresa el anio de lanzamiento (ej. 1995): ");
            int anio = leerEntero(sc);

            System.out.print("Ingresa la puntuacion del 1 al 100 (ej. 95): ");
            int puntuacion = leerEntero(sc);

            System.out.print("Ingresa la plataforma (ej. PC / Consola): ");
            String plataforma = sc.nextLine().trim();

            System.out.print("Ingresa la categoria o genero (ej. RPG): ");
            String categoria = sc.nextLine().trim();

            try (PreparedStatement pstmt = conn.prepareStatement(sqlInsertar)) {
                pstmt.setInt(1, codigo);
                pstmt.setString(2, titulo);
                pstmt.setInt(3, anio);
                pstmt.setInt(4, puntuacion);
                pstmt.setString(5, plataforma);
                pstmt.setString(6, categoria);
                pstmt.executeUpdate();
                System.out.println("\nJuego guardado correctamente en 'catalogo_juegos.db'.");
            }

            System.out.println("\n=== Registros actuales en la tabla 'juegos' ===");
            try (ResultSet rs = stmt.executeQuery(sqlLeer)) {
                while (rs.next()) {
                    System.out.println("Codigo: " + rs.getInt("codigo")
                            + " | Titulo: " + rs.getString("titulo")
                            + " | Anio: " + rs.getInt("anio")
                            + " | Puntuacion: " + rs.getInt("puntuacion")
                            + " | Plataforma: " + rs.getString("plataforma")
                            + " | Categoria: " + rs.getString("categoria"));
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al trabajar con SQLite: " + e.getMessage());
        }
    }

    private static int leerEntero(Scanner sc) {
        while (true) {
            String entrada = sc.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.print("Ingresa un numero entero valido: ");
            }
        }
    }
}