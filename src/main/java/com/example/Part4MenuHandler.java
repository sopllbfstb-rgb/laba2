package com.example;

import com.example.DatabaseUtil;
import com.example.ExcelExporter;
import java.util.Scanner;

public class Part4MenuHandler {
    public static void run(Scanner scanner) {
        System.out.println("\n=== ЧАСТЬ 4: Абстрактный класс Student + Worker ===");

        Worker работник = new Worker();
        scanner.nextLine();

        System.out.print("Введите имя: ");
        работник.setИмя(scanner.nextLine());

        System.out.print("Введите возраст: ");
        работник.setВозраст(scanner.nextInt());

        System.out.print("Введите зарплату: ");
        работник.setЗарплата(scanner.nextDouble());

        System.out.println("\n--- ВВЕДЕННЫЕ ДАННЫЕ ---");
        System.out.println("Имя: " + работник.getИмя());
        System.out.println("Возраст: " + работник.getВозраст());
        System.out.println("Зарплата: " + работник.getЗарплата());

        DatabaseUtil.saveStudentWorker(работник.getИмя(), работник.getВозраст(), работник.getЗарплата());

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