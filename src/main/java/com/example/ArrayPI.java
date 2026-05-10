package com.example;

import java.util.Scanner;

public class ArrayPI {
    protected int[][] матрица1 = new int[7][7];
    protected int[][] матрица2 = new int[7][7];

    public void вводМатриц(Scanner scanner) {
        System.out.println("Введите первую матрицу 7x7 (49 целых чисел):");
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                матрица1[i][j] = scanner.nextInt();
            }
        }
        System.out.println("Введите вторую матрицу 7x7 (49 целых чисел):");
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                матрица2[i][j] = scanner.nextInt();
            }
        }
    }

    public void выводМатрицы(int[][] матрица, String название) {
        System.out.println(название + ":");
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                System.out.print(матрица[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public String матрицаВСтроку(int[][] матрица) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                sb.append(матрица[i][j]);
                if (j < 6) sb.append(",");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}