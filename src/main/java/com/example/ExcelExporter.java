package com.example;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileOutputStream;
import java.sql.*;

public class ExcelExporter {
    public static void exportAll() {
        String[][] экспорт = {
                {"stringbuffer_results", "stringbuffer_export.xlsx"},
                {"matrix_results", "matrix_export.xlsx"},
                {"sort_results", "sort_export.xlsx"},
                {"student_worker_results", "student_worker_export.xlsx"}
        };
        for (String[] exp : экспорт) {
            экспортироватьТаблицу(exp[0], exp[1]);
        }
        System.out.println("Все данные экспортированы в Excel файлы");
    }

    private static void экспортироватьТаблицу(String имяТаблицы, String имяФайла) {
        try (Workbook книга = new XSSFWorkbook(); Connection conn = DatabaseUtil.getConnection()) {
            Sheet лист = книга.createSheet(имяТаблицы);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM " + имяТаблицы);
            ResultSetMetaData метаданные = rs.getMetaData();
            int колвоСтолбцов = метаданные.getColumnCount();

            Row заголовок = лист.createRow(0);
            for (int i = 1; i <= колвоСтолбцов; i++) {
                заголовок.createCell(i - 1).setCellValue(метаданные.getColumnName(i));
            }

            int номерСтроки = 1;
            while (rs.next()) {
                Row строка = лист.createRow(номерСтроки++);
                for (int i = 1; i <= колвоСтолбцов; i++) {
                    строка.createCell(i - 1).setCellValue(rs.getString(i));
                }
            }

            try (FileOutputStream out = new FileOutputStream(имяФайла)) {
                книга.write(out);
            }
            System.out.println("Экспортировано: " + имяФайла);
        } catch (Exception e) {
            System.out.println("Не удалось экспортировать " + имяТаблицы + ": " + e.getMessage());
        }
    }
}