package com.example;

import java.util.Arrays;

public final class Sort extends ArrayPI1D {
    public int[] сортироватьПоВозрастанию() {
        int[] отсортированный = массив.clone();
        Arrays.sort(отсортированный);
        return отсортированный;
    }

    public int[] сортироватьПоУбыванию() {
        int[] отсортированный = массив.clone();
        for (int i = 0; i < 35; i++) {
            for (int j = i + 1; j < 35; j++) {
                if (отсортированный[i] < отсортированный[j]) {
                    int временная = отсортированный[i];
                    отсортированный[i] = отсортированный[j];
                    отсортированный[j] = временная;
                }
            }
        }
        return отсортированный;
    }
}