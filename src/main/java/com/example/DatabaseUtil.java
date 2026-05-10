package com.example;

import java.sql.*;

public class DatabaseUtil {
    // Используем существующую базу данных "postgres"
    private static final String URL = "jdbc:postgresql://localhost:5432/postgres";
    private static final String USER = "postgres";
    private static final String PASSWORD = "gavno005";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void createTablesIfNotExist() {
        String[] queries = {
                "CREATE TABLE IF NOT EXISTS math_results (" +
                        "id SERIAL PRIMARY KEY, operation VARCHAR(50), operand1 VARCHAR(50), " +
                        "operand2 VARCHAR(50), result VARCHAR(100), created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)",

                "CREATE TABLE IF NOT EXISTS string_results (" +
                        "id SERIAL PRIMARY KEY, operation VARCHAR(50), input TEXT, " +
                        "result TEXT, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)",

                "CREATE TABLE IF NOT EXISTS integer_check_results (" +
                        "id SERIAL PRIMARY KEY, input_value VARCHAR(50), is_integer BOOLEAN, " +
                        "is_even BOOLEAN, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)"
        };

        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            for (String query : queries) {
                stmt.execute(query);
            }
            System.out.println(" Таблицы успешно созданы в базе данных 'postgres'!");
        } catch (SQLException e) {
            System.err.println(" Ошибка создания таблиц: " + e.getMessage());
        }
    }

    public static void showAllTables() {
        String query = "SELECT tablename FROM pg_tables WHERE schemaname = 'public'";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("\n=== Таблицы в PostgreSQL (БД: postgres) ===");
            boolean hasTables = false;
            while (rs.next()) {
                String tableName = rs.getString("tablename");
                System.out.println(" " + tableName);
                hasTables = true;
            }
            if (!hasTables) {
                System.out.println("Таблицы не найдены.");
            }
        } catch (SQLException e) {
            System.err.println(" Ошибка: " + e.getMessage());
        }
    }

    public static void saveMathResult(String op, String a, String b, String res) {
        String sql = "INSERT INTO math_results(operation, operand1, operand2, result) VALUES(?,?,?,?)";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, op);
            pstmt.setString(2, a);
            pstmt.setString(3, b);
            pstmt.setString(4, res);
            pstmt.executeUpdate();
            System.out.println(" Сохранено в PostgreSQL: " + op + " = " + res);
        } catch (SQLException e) {
            System.err.println(" Ошибка сохранения: " + e.getMessage());
        }
    }

    public static void saveStringResult(String op, String input, String result) {
        String sql = "INSERT INTO string_results(operation, input, result) VALUES(?,?,?)";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, op);
            pstmt.setString(2, input);
            pstmt.setString(3, result);
            pstmt.executeUpdate();
            System.out.println(" Сохранено в PostgreSQL: " + op);
        } catch (SQLException e) {
            System.err.println(" Ошибка сохранения: " + e.getMessage());
        }
    }

    public static void saveIntegerCheck(String val, boolean isInt, boolean isEven) {
        String sql = "INSERT INTO integer_check_results(input_value, is_integer, is_even) VALUES(?,?,?)";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, val);
            pstmt.setBoolean(2, isInt);
            pstmt.setBoolean(3, isEven);
            pstmt.executeUpdate();
            System.out.println(" Сохранено в PostgreSQL: " + val);
        } catch (SQLException e) {
            System.err.println("Ошибка сохранения: " + e.getMessage());
        }
    }
}