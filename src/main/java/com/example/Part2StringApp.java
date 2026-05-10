package com.example;

import java.util.Scanner;

public class Part2StringApp {
    public static void run(Scanner scanner) {
        System.out.println("\n=== ЧАСТЬ 2: СТРОКИ (ДЛИНА, ОБЪЕДИНЕНИЕ, СРАВНЕНИЕ) ===");
        scanner.nextLine(); // очистка буфера

        System.out.print("Введите первую строку (минимум 50 символов): ");
        String str1 = scanner.nextLine();
        while (str1.length() < 50) {
            System.out.print(" Строка слишком короткая! Введите минимум 50 символов: ");
            str1 = scanner.nextLine();
        }

        System.out.print("Введите вторую строку (минимум 50 символов): ");
        String str2 = scanner.nextLine();
        while (str2.length() < 50) {
            System.out.print(" Строка слишком короткая! Введите минимум 50 символов: ");
            str2 = scanner.nextLine();
        }

        System.out.println("\n--- РЕЗУЛЬТАТЫ ---");

        // Вывод введенных строк
        System.out.println(" Первая строка: " + str1);
        System.out.println(" Вторая строка: " + str2);
        DatabaseUtil.saveStringResult("Вывод строк", str1 + " | " + str2, "Строки выведены");

        // Подсчет длины
        int len1 = str1.length();
        int len2 = str2.length();
        System.out.println("Длина первой строки: " + len1);
        System.out.println(" Длина второй строки: " + len2);
        DatabaseUtil.saveStringResult("Подсчет длины", str1 + " | " + str2, "Длина1=" + len1 + ", Длина2=" + len2);

        // Объединение строк
        String combined = str1 + str2;
        System.out.println(" Объединенная строка: " + combined);
        DatabaseUtil.saveStringResult("Объединение строк", str1 + " + " + str2, combined);

        // Сравнение строк
        boolean isEqual = str1.equals(str2);
        System.out.println("⚖ Строки равны? " + (isEqual ? "ДА" : "НЕТ"));
        DatabaseUtil.saveStringResult("Сравнение строк", str1 + " vs " + str2, String.valueOf(isEqual));

        System.out.println("\n Все результаты сохранены в PostgreSQL!");
    }
}