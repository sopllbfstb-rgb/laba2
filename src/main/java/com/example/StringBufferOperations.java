package com.example;

public class StringBufferOperations {
    public static String обратныйПорядок(String входнаяСтрока) {
        return new StringBuilder(входнаяСтрока).reverse().toString();
    }

    public static String добавитьСтроки(String строка1, String строка2) {
        return строка1 + строка2;
    }
}