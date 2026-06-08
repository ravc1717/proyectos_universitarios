package com.facturacion.utils;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import com.facturacion.service.Calculo; // 🔥 IMPORTANTE

class CalculoTest {

    @Test
    void testResta() {
        Calculo calculos = new Calculo();
        int resultado = calculos.resta(5, 3);
        assertEquals(2, resultado);
    }

    @Test
    void testMultiplicacion() {
        Calculo calculos = new Calculo();
        int resultado = calculos.multiplicacion(5, 3);
        assertEquals(15, resultado);
    }

    @Test
    void testDivision() {
        Calculo calculos = new Calculo();
        int resultado = calculos.division(10, 5);
        assertEquals(2, resultado);
    }

    @Test
    void testDivisionError() {
        Calculo calculos = new Calculo();

        assertThrows(ArithmeticException.class, () -> {
            calculos.division(10, 0);
        });
    }

    @Test
    void testDolarAColon() {
        Calculo calculos = new Calculo();
        double resultado = calculos.dolarAColon(10);
        assertEquals(87.5, resultado); // ✅ CORREGIDO
    }

    @Test
    void testColonADolar() {
        Calculo calculos = new Calculo();
        double resultado = calculos.colonADolar(87.5);
        assertEquals(10, resultado); // ✅ CORREGIDO
    }
}