package com.facturacion.utils;

public class Calculo {

    // RESTA
    public double resta(double a, double b) {
        return a - b;
    }

    // MULTIPLICACIÓN
    public double multiplicacion(double a, double b) {
        return a * b;
    }

    // DIVISIÓN
    public double division(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("No se puede dividir entre 0");
        }
        return a / b;
    }

	public double colonADolar(double d) {
		// TODO Auto-generated method stub
		return 0;
	}

	public double dolarAColon(int i) {
		// TODO Auto-generated method stub
		return 0;
	}
}