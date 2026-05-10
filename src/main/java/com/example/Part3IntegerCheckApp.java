package com.example;

import java.util.Scanner;

public class Part3IntegerCheckApp {
    public static void run(Scanner scanner) {
        System.out.println("\n=== ЧАСТЬ 3: ПРОВЕРКА ЧИСЕЛ НА ЦЕЛОСТЬ И ЧЕТНОСТЬ ===");
        System.out.print("Сколько чисел вы хотите проверить ");
        int count = scanner.nextInt();

        System.out.println("\n--- РЕЗУЛЬТАТЫ ---");

        for (int i = 1; i <= count; i++) {
            System.out.print("Введите число " + i + ": ");
            String input = scanner.next();

            try {
                int num = Integer.parseInt(input);
                boolean isEven = (num % 2 == 0);

                System.out.println("   ✓ " + input + " - это ЦЕЛОЕ число");
                System.out.println("   ✓ " + input + " - " + (isEven ? "ЧЕТНОЕ" : "НЕЧЕТНОЕ"));
                System.out.println("   ---");

                DatabaseUtil.saveIntegerCheck(input, true, isEven);

            } catch (NumberFormatException e) {
                System.out.println("   ✗ ОШИБКА: " + input + " - это НЕ целое число");
                System.out.println("   ---");
                DatabaseUtil.saveIntegerCheck(input, false, false);
            }
        }

        System.out.println("\n Все результаты сохранены в PostgreSQL");
    }
}