package com.example;

public class Roata {
    private Integer raza;

    public Roata(Integer raza) {
        this.raza = raza;
    }

    // Conform cerinței: (2 * 3.14 * raza)
    public double calculeazaArie() {
        return 2 * 3.14 * raza;
    }
}