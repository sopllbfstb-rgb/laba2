package com.example;

import java.util.Scanner;

public class Part1MathApp {
    public static void run(Scanner scanner) {
        System.out.println("\n=== ЧАСТЬ 1: МАТЕМАТИЧЕСКИЕ ОПЕРАЦИИ ===");
        System.out.print("Введите первое число: ");
        double a = scanner.nextDouble();
        System.out.print("Введите второе число: ");
        double b = scanner.nextDouble();

        System.out.println("\n--- РЕЗУЛЬТАТЫ ---");

        // 1. Сложение
        double sum = a + b;
        System.out.println(" Сложение: " + a + " + " + b + " = " + sum);
        DatabaseUtil.saveMathResult("Сложение", String.valueOf(a), String.valueOf(b), String.valueOf(sum));

        // 2. Вычитание
        double sub = a - b;
        System.out.println(" Вычитание: " + a + " - " + b + " = " + sub);
        DatabaseUtil.saveMathResult("Вычитание", String.valueOf(a), String.valueOf(b), String.valueOf(sub));

        // 3. Умножение
        double mul = a * b;
        System.out.println(" Умножение: " + a + " * " + b + " = " + mul);
        DatabaseUtil.saveMathResult("Умножение", String.valueOf(a), String.valueOf(b), String.valueOf(mul));

        // 4. Деление
        if (b != 0) {
            double div = a / b;
            System.out.println("Деление: " + a + " / " + b + " = " + div);
            DatabaseUtil.saveMathResult("Деление", String.valueOf(a), String.valueOf(b), String.valueOf(div));
        } else {
            System.out.println("Деление: на ноль делить нельзя!");
            DatabaseUtil.saveMathResult("Деление", String.valueOf(a), String.valueOf(b), "Ошибка: деление на 0");
        }

        // 5. Деление по модулю (остаток) - только для целых
        if (a == (long) a && b == (long) b && b != 0) {
            long mod = (long) a % (long) b;
            System.out.println("Остаток от деления: " + (long) a + " % " + (long) b + " = " + mod);
            DatabaseUtil.saveMathResult("Деление по модулю", String.valueOf(a), String.valueOf(b), String.valueOf(mod));
        } else {
            System.out.println("Остаток от деления: требуется два целых числа и b ≠ 0");
            DatabaseUtil.saveMathResult("Деление по модулю", String.valueOf(a), String.valueOf(b), "Неприменимо");
        }

        // 6. Модуль числа
        double absA = Math.abs(a);
        double absB = Math.abs(b);
        System.out.println("Модуль числа " + a + " = " + absA);
        System.out.println("Модуль числа " + b + " = " + absB);
        DatabaseUtil.saveMathResult("Модуль числа a", String.valueOf(a), "", String.valueOf(absA));
        DatabaseUtil.saveMathResult("Модуль числа b", String.valueOf(b), "", String.valueOf(absB));

        // 7. Возведение в степень
        double power = Math.pow(a, b);
        System.out.println("Возведение в степень: " + a + " ^ " + b + " = " + power);
        DatabaseUtil.saveMathResult("Возведение в степень", String.valueOf(a), String.valueOf(b), String.valueOf(power));

        System.out.println("\n Все результаты сохранены в PostgreSQL!");
    }
}