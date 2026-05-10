package com.example;

import com.example.DatabaseUtil;
import com.example.ExcelExporter;
import java.util.Scanner;

public class Part2MenuHandler {
    public static void run(Scanner scanner) {
        System.out.println("\n=== ЧАСТЬ 2: Умножение матриц 7x7 ===");

        Matrix обработчик = new Matrix();
        обработчик.вводМатриц(scanner);

        обработчик.выводМатрицы(обработчик.матрица1, "Матрица 1");
        обработчик.выводМатрицы(обработчик.матрица2, "Матрица 2");

        DatabaseUtil.saveMatrix("matrix1", обработчик.матрицаВСтроку(обработчик.матрица1));
        DatabaseUtil.saveMatrix("matrix2", обработчик.матрицаВСтроку(обработчик.матрица2));

        int[][] произведение = обработчик.умножить();
        обработчик.выводМатрицы(произведение, "Произведение матриц");
        DatabaseUtil.saveMatrix("product", обработчик.матрицаВСтроку(произведение));

        System.out.println("\n1. Показать все таблицы");
        System.out.println("2. Экспортировать все данные в Excel");
        System.out.print("Выберите пункт: ");
        int выбор = scanner.nextInt();

        if (выбор == 1) {
            DatabaseUtil.showTables();
        } else if (выбор == 2) {
            ExcelExporter.exportAll();
        }
    }
}