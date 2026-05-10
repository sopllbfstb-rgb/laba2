package com.example;

import com.example.DatabaseUtil;
import com.example.ExcelExporter;
import java.util.Scanner;

public class Part1MenuHandler {
    private static String строка1 = "";
    private static String строка2 = "";

    public static void run(Scanner scanner) {
        System.out.println("\n=== ЧАСТЬ 1: StringBuffer (работа со строками) ===");
        scanner.nextLine();

        System.out.print("Введите первую строку (не менее 50 символов): ");
        строка1 = scanner.nextLine();
        while (строка1.length() < 50) {
            System.out.print("Слишком короткая строка! Введите не менее 50 символов: ");
            строка1 = scanner.nextLine();
        }

        System.out.print("Введите вторую строку (не менее 50 символов): ");
        строка2 = scanner.nextLine();
        while (строка2.length() < 50) {
            System.out.print("Слишком короткая строка! Введите не менее 50 символов: ");
            строка2 = scanner.nextLine();
        }

        System.out.println("\n1. Показать все таблицы");
        System.out.println("2. Создать таблицы");
        System.out.println("3. Изменить порядок символов строки на обратный");
        System.out.println("4. Добавить одну строку в другую");
        System.out.println("5. Экспортировать все данные в Excel");
        System.out.print("Выберите пункт (1-5): ");

        int выбор = scanner.nextInt();

        switch (выбор) {
            case 1:
                DatabaseUtil.showTables();
                break;
            case 2:
                DatabaseUtil.createTables();
                break;
            case 3:
                String перевернутая = StringBufferOperations.обратныйПорядок(строка1);
                System.out.println("Строка в обратном порядке: " + перевернутая);
                DatabaseUtil.saveStringBufferResult("обратный порядок", строка1, перевернутая);
                break;
            case 4:
                String объединенная = StringBufferOperations.добавитьСтроки(строка1, строка2);
                System.out.println("Результат объединения: " + объединенная);
                DatabaseUtil.saveStringBufferResult("объединение", строка1 + " + " + строка2, объединенная);
                break;
            case 5:
                ExcelExporter.exportAll();
                break;
            default:
                System.out.println("Неверный выбор");
        }
    }
}