package com.example;

import java.util.Scanner;

public class Part4StringSubApp {
    public static void run(Scanner scanner) {
        System.out.println("\n=== ЧАСТЬ 4: СТРОКИ (SUBSTRING, РЕГИСТРЫ, ENDSWITH) ===");
        scanner.nextLine(); // очистка буфера

        System.out.print("Введите первую строку: ");
        String str1 = scanner.nextLine();
        System.out.print("Введите вторую строку: ");
        String str2 = scanner.nextLine();

        System.out.println("\n--- ВВЕДЕННЫЕ СТРОКИ ---");
        System.out.println(" Первая строка: " + str1);
        System.out.println(" Вторая строка: " + str2);
        DatabaseUtil.saveStringResult("Вывод строк", str1 + " | " + str2, "Строки выведены");

        // 1. Substring по индексам
        System.out.println("\n--- SUBSTRING (ПОДСТРОКА ПО ИНДЕКСАМ) ---");
        System.out.println("Длина первой строки: " + str1.length());
        System.out.print("Введите начальный индекс: ");
        int start = scanner.nextInt();
        System.out.print("Введите конечный индекс: ");
        int end = scanner.nextInt();

        if (start >= 0 && end <= str1.length() && start < end) {
            String substring = str1.substring(start, end);
            System.out.println("Подстрока с " + start + " по " + end + ": \"" + substring + "\"");
            DatabaseUtil.saveStringResult("Substring по индексам", str1, "Индексы " + start + "-" + end + ": " + substring);
        } else {
            System.out.println(" Ошибка: неверные индексы!");
            DatabaseUtil.saveStringResult("Substring по индексам", str1, "Ошибка: неверные индексы");
        }

        // 2. Перевод в верхний и нижний регистры
        System.out.println("\n--- РЕГИСТРЫ СТРОК ---");
        String upper1 = str1.toUpperCase();
        String lower1 = str1.toLowerCase();
        String upper2 = str2.toUpperCase();
        String lower2 = str2.toLowerCase();

        System.out.println(" Первая строка в ВЕРХНЕМ регистре: " + upper1);
        System.out.println("Первая строка в НИЖНЕМ регистре: " + lower1);
        System.out.println(" Вторая строка в ВЕРХНЕМ регистре: " + upper2);
        System.out.println(" Вторая строка в НИЖНЕМ регистре: " + lower2);

        DatabaseUtil.saveStringResult("Регистры строк", str1 + " | " + str2,
                "Upper1: " + upper1 + ", Lower1: " + lower1);

        // 3. Поиск подстроки и endsWith
        System.out.println("\n--- ПОИСК ПОДСТРОКИ И ENDSWITH ---");
        scanner.nextLine(); // очистка
        System.out.print("Введите подстроку для поиска в первой строке: ");
        String searchStr = scanner.nextLine();

        boolean contains = str1.contains(searchStr);
        System.out.println(" Строка содержит \"" + searchStr + "\"? " + (contains ? "ДА" : "НЕТ"));

        boolean endsWith = str1.endsWith(searchStr);
        System.out.println(" Строка ЗАКАНЧИВАЕТСЯ на \"" + searchStr + "\"? " + (endsWith ? "ДА" : "НЕТ"));

        DatabaseUtil.saveStringResult("Поиск подстроки и endsWith", str1,
                "Подстрока: " + searchStr + ", contains=" + contains + ", endsWith=" + endsWith);

        System.out.println("\n Все результаты сохранены в PostgreSQL!");
    }
}