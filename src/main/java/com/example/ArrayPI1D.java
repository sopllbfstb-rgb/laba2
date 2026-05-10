package com.example;

import java.util.Scanner;

public class ArrayPI1D {
    protected int[] массив = new int[35];

    public void вводМассива(Scanner scanner) {
        System.out.println("Введите 35 целых чисел:");
        for (int i = 0; i < 35; i++) {
            массив[i] = scanner.nextInt();
        }
    }

    public void выводМассива(String название, int[] arr) {
        System.out.print(название + ": ");
        for (int значение : arr) {
            System.out.print(значение + " ");
        }
        System.out.println();
    }

    public String массивВСтроку(int[] arr) {
        StringBuilder sb = new StringBuilder();
        for (int значение : arr) {
            sb.append(значение).append(" ");
        }
        return sb.toString().trim();
    }
}