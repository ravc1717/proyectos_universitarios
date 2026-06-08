package com.facturacion.service;

public class Calculo {

    // RESTA
    public int resta(int a, int b) {
        return a - b;
    }

    // MULTIPLICACIÓN
    public int multiplicacion(int a, int b) {
        return a * b;
    }

    // DIVISIÓN
    public int division(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("No se puede dividir entre cero");
        }
        return a / b;
    }

    // DÓLARES → COLONES
    public double dolarAColon(double dolares) {
        return dolares * 8.75;
    }

    // COLONES → DÓLARES
    public double colonADolar(double colones) {
        return colones / 8.75;
    }
}