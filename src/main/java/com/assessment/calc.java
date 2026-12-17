package com.assessment;

/**
 * Simple Java Calculator supporting basic arithmetic operations.
 */
public class calc {

    /**
     * Returns the sum of two numbers.
     */
    public double add(double a, double b) {
        return a + b;
    }

    /**
     * Returns the difference of two numbers (a - b).
     */
    public double subtract(double a, double b) {
        return a - b;
    }

    /**
     * Returns the product of two numbers.
     */
    public double multiply(double a, double b) {
        return a * b;
    }

    /**
     * Returns the quotient of two numbers (a / b).
     *
     * @throws IllegalArgumentException if divisor {@code b} is zero
     */
    public double divide(double a, double b) {
        if (b == 0.0) {
            throw new IllegalArgumentException("Division by zero is not allowed.");
        }
        return a / b;
    }
}
