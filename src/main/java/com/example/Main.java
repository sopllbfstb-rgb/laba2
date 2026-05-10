package com.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("");
        System.out.println("   КОНСОЛЬНОЕ ПРИЛОЖЕНИЕ С POSTGRESQL");
        System.out.println("");

        // Создаем таблицы при запуске
        DatabaseUtil.createTablesIfNotExist();

        while (true) {
            System.out.println("\n");
            System.out.println("                    ГЛАВНОЕ МЕНЮ");
            System.out.println("");
            System.out.println(" 1. ЧАСТЬ 1: Математические операции");
            System.out.println("    - Сложение, вычитание, умножение, деление");
            System.out.println("    - Деление по модулю, модуль числа, степень");
            System.out.println(" 2. ЧАСТЬ 2: Строки (длина, объединение, сравнение)");
            System.out.println(" 3. ЧАСТЬ 3: Проверка на целое и четность");
            System.out.println(" 4. ЧАСТЬ 4: Строки (substring, регистры, endsWith)");
            System.out.println(" 5. Вывести все таблицы из PostgreSQL");
            System.out.println(" 6. Создать таблицы заново");
            System.out.println(" 7. Сохранить все данные в Excel");
            System.out.println(" 0. Выход");
            System.out.println("------------------------------------");
            System.out.print("Выберите пункт от 1 до 7: ");

            int choice;
            try {
                choice = scanner.nextInt();
            } catch (Exception e) {
                System.out.println(" Ошибка! Введите число.");
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    Part1MathApp.run(scanner);
                    break;
                case 2:
                    Part2StringApp.run(scanner);
                    break;
                case 3:
                    Part3IntegerCheckApp.run(scanner);
                    break;
                case 4:
                    Part4StringSubApp.run(scanner);
                    break;
                case 5:
                    DatabaseUtil.showAllTables();
                    break;
                case 6:
                    DatabaseUtil.createTablesIfNotExist();
                    break;
                case 7:
                    ExcelExporter.exportAllToExcel();
                    break;
                case 0:
                    System.out.println("\n досики");
                    scanner.close();
                    return;
                default:
                    System.out.println(" Неверный выбор! Попробуйте снова.");
            }
        }
    }
}