package com.example;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DatabaseUtil.createTables();

        while (true) {
            System.out.println("\n==================================================");
            System.out.println("    ЛАБОРАТОРНАЯ РАБОТА (StringBuffer + ООП)");
            System.out.println("==================================================");
            System.out.println("1. Часть 1: StringBuffer (обратный порядок + добавление)");
            System.out.println("2. Часть 2: Матрицы 7x7 (умножение)");
            System.out.println("3. Часть 3: Сортировка пузырьком (35 элементов)");
            System.out.println("4. Часть 4: Абстрактный класс Student + Worker");
            System.out.println("5. Показать все таблицы");
            System.out.println("6. Создать таблицы");
            System.out.println("7. Экспортировать все данные в Excel");
            System.out.println("0. Выход");
            System.out.print("Выберите пункт от 1 до 7 ");

            int выбор = scanner.nextInt();

            switch (выбор) {
                case 1:
                    Part1MenuHandler.run(scanner);
                    break;
                case 2:
                    Part2MenuHandler.run(scanner);
                    break;
                case 3:
                    Part3MenuHandler.run(scanner);
                    break;
                case 4:
                    Part4MenuHandler.run(scanner);
                    break;
                case 5:
                    DatabaseUtil.showTables();
                    break;
                case 6:
                    DatabaseUtil.createTables();
                    break;
                case 7:
                    ExcelExporter.exportAll();
                    break;
                case 0:
                    System.out.println("досики");
                    scanner.close();
                    return;
                default:
                    System.out.println("Неверный выбор. Попробуйте снова.");
            }
        }
    }
}