package com.example;

import java.sql.*;
import java.io.FileOutputStream;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelExporter {
    public static void exportAllToExcel() {
        String[] tables = {"math_results", "string_results", "integer_check_results"};

        try (Workbook workbook = new XSSFWorkbook()) {
            for (String table : tables) {
                Sheet sheet = workbook.createSheet(table);
                String query = "SELECT * FROM " + table;

                try (Connection conn = DatabaseUtil.getConnection();
                     Statement stmt = conn.createStatement();
                     ResultSet rs = stmt.executeQuery(query)) {

                    ResultSetMetaData meta = rs.getMetaData();
                    int columnCount = meta.getColumnCount();

                    // Создаем заголовок
                    Row header = sheet.createRow(0);
                    for (int i = 1; i <= columnCount; i++) {
                        header.createCell(i - 1).setCellValue(meta.getColumnName(i));
                    }

                    // Заполняем данные
                    int rowNum = 1;
                    while (rs.next()) {
                        Row row = sheet.createRow(rowNum++);
                        for (int i = 1; i <= columnCount; i++) {
                            row.createCell(i - 1).setCellValue(rs.getString(i));
                        }
                    }
                    System.out.println(" Экспортирована таблица: " + table);
                } catch (SQLException e) {
                    System.out.println("  Таблица " + table + " не найдена или пуста");
                }
            }

            try (FileOutputStream out = new FileOutputStream("database_export.xlsx")) {
                workbook.write(out);
            }
            System.out.println("\n Данные экспортированы в файл: database_export.xlsx");
        } catch (Exception e) {
            System.err.println("Ошибка экспорта: " + e.getMessage());
        }
    }
}