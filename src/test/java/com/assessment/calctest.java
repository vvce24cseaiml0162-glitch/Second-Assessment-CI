package com.assessment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * JUnit 5 test suite for {@link calc}.
 */
class calctest {

    private static final double DELTA = 1e-9;
    private calc calculator;

    @BeforeEach
    void setUp() {
        calculator = new calc();
    }

    @Test
    @DisplayName("Addition returns correct sum")
    void testAddition() {
        assertEquals(8.0, calculator.add(5.0, 3.0), DELTA);
        assertEquals(-2.0, calculator.add(-5.0, 3.0), DELTA);
        assertEquals(0.0, calculator.add(0.0, 0.0), DELTA);
    }

    @Test
    @DisplayName("Subtraction returns correct difference")
    void testSubtraction() {
        assertEquals(2.0, calculator.subtract(5.0, 3.0), DELTA);
        assertEquals(-8.0, calculator.subtract(-5.0, 3.0), DELTA);
        assertEquals(5.0, calculator.subtract(5.0, 0.0), DELTA);
    }

    @Test
    @DisplayName("Multiplication returns correct product")
    void testMultiplication() {
        assertEquals(15.0, calculator.multiply(5.0, 3.0), DELTA);
        assertEquals(-15.0, calculator.multiply(-5.0, 3.0), DELTA);
        assertEquals(0.0, calculator.multiply(5.0, 0.0), DELTA);
    }

    @Test
    @DisplayName("Division returns correct quotient")
    void testDivision() {
        assertEquals(2.5, calculator.divide(5.0, 2.0), DELTA);
        assertEquals(-2.5, calculator.divide(-5.0, 2.0), DELTA);
        assertEquals(0.0, calculator.divide(0.0, 5.0), DELTA);
    }

    @Test
    @DisplayName("Division by zero throws IllegalArgumentException")
    void testDivisionByZero() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.divide(10.0, 0.0)
        );
        assertEquals("Division by zero is not allowed.", ex.getMessage());
    }
}
