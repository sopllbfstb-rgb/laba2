package com.example;

import java.sql.*;

public class DatabaseUtil {
    private static final String URL = "jdbc:postgresql://localhost:5432/postgres";
    private static final String USER = "postgres";
    private static final String PASSWORD = "gavno005";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void createTables() {
        String[] запросы = {
                "CREATE TABLE IF NOT EXISTS stringbuffer_results (id SERIAL PRIMARY KEY, operation VARCHAR(100), input TEXT, result TEXT, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)",
                "CREATE TABLE IF NOT EXISTS matrix_results (id SERIAL PRIMARY KEY, matrix_name VARCHAR(50), matrix_data TEXT, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)",
                "CREATE TABLE IF NOT EXISTS sort_results (id SERIAL PRIMARY KEY, array_original TEXT, array_sorted_asc TEXT, array_sorted_desc TEXT, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)",
                "CREATE TABLE IF NOT EXISTS student_worker_results (id SERIAL PRIMARY KEY, name VARCHAR(100), age INT, salary DOUBLE PRECISION, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)"
        };
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            for (String запрос : запросы) {
                stmt.execute(запрос);
            }
            System.out.println("Таблицы успешно созданы");
        } catch (SQLException e) {
            System.out.println("Ошибка создания таблиц: " + e.getMessage());
        }
    }

    public static void showTables() {
        String запрос = "SELECT tablename FROM pg_tables WHERE schemaname='public'";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(запрос)) {
            System.out.println("\nТаблицы в PostgreSQL:");
            boolean естьТаблицы = false;
            while (rs.next()) {
                System.out.println(" - " + rs.getString("tablename"));
                естьТаблицы = true;
            }
            if (!естьТаблицы) {
                System.out.println("Таблицы не найдены. Выберите пункт 6 для создания таблиц.");
            }
        } catch (SQLException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public static void saveStringBufferResult(String операция, String входныеДанные, String результат) {
        String sql = "INSERT INTO stringbuffer_results(operation, input, result) VALUES(?,?,?)";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, операция);
            pstmt.setString(2, входныеДанные);
            pstmt.setString(3, результат);
            pstmt.executeUpdate();
            System.out.println("Сохранено в базу данных: " + операция);
        } catch (SQLException e) {
            System.out.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    public static void saveMatrix(String имяМатрицы, String данныеМатрицы) {
        String sql = "INSERT INTO matrix_results(matrix_name, matrix_data) VALUES(?,?)";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, имяМатрицы);
            pstmt.setString(2, данныеМатрицы);
            pstmt.executeUpdate();
            System.out.println("Матрица сохранена: " + имяМатрицы);
        } catch (SQLException e) {
            System.out.println("Ошибка сохранения матрицы: " + e.getMessage());
        }
    }

    public static void saveSortResult(String оригинал, String по_возрастанию, String по_убыванию) {
        String sql = "INSERT INTO sort_results(array_original, array_sorted_asc, array_sorted_desc) VALUES(?,?,?)";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, оригинал);
            pstmt.setString(2, по_возрастанию);
            pstmt.setString(3, по_убыванию);
            pstmt.executeUpdate();
            System.out.println("Результаты сортировки сохранены в базу данных");
        } catch (SQLException e) {
            System.out.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    public static void saveStudentWorker(String имя, int возраст, double зарплата) {
        String sql = "INSERT INTO student_worker_results(name, age, salary) VALUES(?,?,?)";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, имя);
            pstmt.setInt(2, возраст);
            pstmt.setDouble(3, зарплата);
            pstmt.executeUpdate();
            System.out.println("Данные студента/работника сохранены в базу данных");
        } catch (SQLException e) {
            System.out.println("Ошибка сохранения: " + e.getMessage());
        }
    }
}