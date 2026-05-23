package ru.netology;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class CalculatorTest {

    private Calculator calculator = new Calculator();

    @Test
    public void testAdd_positiveNumbers_success() {
        int a = 5;
        int b = 3;

        int result = calculator.add(a, b);

        Assertions.assertEquals(8, result);
    }

    @Test
    public void testMultiply_positiveNumbers_success() {
        int a = 4;
        int b = 3;

        int result = calculator.multiply(a, b);

        Assertions.assertEquals(12, result);
    }

    @Test
    public void testDivide_positiveNumbers_success() {
        double a = 10;
        double b = 2;

        double result = calculator.divide(a, b);

        Assertions.assertEquals(5.0, result);
    }
}