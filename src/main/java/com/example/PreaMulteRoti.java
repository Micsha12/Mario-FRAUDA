package com.example;

public class PreaMulteRoti extends Exception {
    public PreaMulteRoti() {
        super("Nu se pot adăuga mai mult de 4 roți.");
    }

    public PreaMulteRoti(String message) {
        super(message);
    }
    
    public PreaMulteRoti() {
        super("Masina contine deja 4 roti!");
    }
}