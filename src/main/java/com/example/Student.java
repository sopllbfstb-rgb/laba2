package com.example;

public abstract class Student {
    private String имя;
    private int возраст;

    public void setИмя(String имя) {
        this.имя = имя;
    }

    public String getИмя() {
        return имя;
    }

    public void setВозраст(int возраст) {
        this.возраст = возраст;
    }

    public int getВозраст() {
        return возраст;
    }
}