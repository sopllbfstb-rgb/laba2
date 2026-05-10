package com.example;

import com.example.DatabaseUtil;
import com.example.ExcelExporter;
import java.util.Scanner;

public class Part3MenuHandler {
    public static void run(Scanner scanner) {
        System.out.println("\n=== ЧАСТЬ 3: Сортировка пузырьком (35 элементов) ===");

        Sort сортировщик = new Sort();
        сортировщик.вводМассива(scanner);
        сортировщик.выводМассива("Исходный массив", сортировщик.массив);

        int[] по_возрастанию = сортировщик.сортироватьПоВозрастанию();
        int[] по_убыванию = сортировщик.сортироватьПоУбыванию();

        сортировщик.выводМассива("По возрастанию", по_возрастанию);
        сортировщик.выводМассива("По убыванию", по_убыванию);

        DatabaseUtil.saveSortResult(
                сортировщик.массивВСтроку(сортировщик.массив),
                сортировщик.массивВСтроку(по_возрастанию),
                сортировщик.массивВСтроку(по_убыванию)
        );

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