package com.example;

public final class Matrix extends ArrayPI {
    public int[][] умножить() {
        int[][] результат = new int[7][7];
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                for (int k = 0; k < 7; k++) {
                    результат[i][j] += матрица1[i][k] * матрица2[k][j];
                }
            }
        }
        return результат;
    }
}