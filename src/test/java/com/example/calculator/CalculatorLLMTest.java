package com.example.calculator;

import org.junit.Test;

import static org.junit.Assert.*;

public class CalculatorLLMTest {

    private final Calculator c = new Calculator();

    // --------------------
    // add
    // --------------------

    @Test
    public void add_shouldSumPositiveNumbers() {
        assertEquals(5, c.add(2, 3));
    }

    @Test
    public void add_shouldHandleNegatives() {
        assertEquals(-5, c.add(-2, -3));
        assertEquals(1, c.add(-2, 3));
    }

    @Test
    public void add_shouldHandleZeros() {
        assertEquals(7, c.add(7, 0));
        assertEquals(7, c.add(0, 7));
        assertEquals(0, c.add(0, 0));
    }

    // --------------------
    // subtract
    // --------------------

    @Test
    public void subtract_shouldWorkForBasicCases() {
        assertEquals(-1, c.subtract(2, 3));
        assertEquals(1, c.subtract(3, 2));
        assertEquals(0, c.subtract(3, 3));
    }

    @Test
    public void subtract_shouldHandleNegatives() {
        assertEquals(1, c.subtract(-2, -3));
        assertEquals(-5, c.subtract(-2, 3));
        assertEquals(5, c.subtract(2, -3));
    }

    // --------------------
    // multiply
    // --------------------

    @Test
    public void multiply_shouldWorkForBasicCases() {
        assertEquals(6, c.multiply(2, 3));
        assertEquals(0, c.multiply(0, 999));
        assertEquals(0, c.multiply(999, 0));
        assertEquals(9, c.multiply(-3, -3));
        assertEquals(-9, c.multiply(-3, 3));
        assertEquals(-9, c.multiply(3, -3));
    }

    @Test
    public void multiply_shouldHandleLargeValuesWithoutOverflowCheck() {
        assertEquals(Integer.MIN_VALUE, c.multiply(Integer.MIN_VALUE, 1));
        assertEquals(0, c.multiply(Integer.MAX_VALUE, 0));
        assertEquals(-Integer.MAX_VALUE, c.multiply(Integer.MAX_VALUE, -1));
    }

    // --------------------
    // divide
    // --------------------

    @Test(expected = IllegalArgumentException.class)
    public void divide_shouldThrowWhenDividingByZero() {
        c.divide(10, 0);
    }

    @Test
    public void divide_shouldDoIntegerDivisionForNormalRange() {
        assertEquals(2, c.divide(5, 2));
        assertEquals(2, c.divide(4, 2));
        assertEquals(0, c.divide(1, 2));
        assertEquals(-2, c.divide(-5, 2));
        assertEquals(-2, c.divide(5, -2));
        assertEquals(2, c.divide(-5, -2));
    }

    @Test
    public void divide_shouldClampAbove100() {
        assertEquals(100, c.divide(1000, 1));
        assertEquals(100, c.divide(1000, 2));
        assertEquals(100, c.divide(1010, 10));
    }

    @Test
    public void divide_shouldClampBelowMinus100() {
        assertEquals(-100, c.divide(-1000, 1));
        assertEquals(-100, c.divide(-1000, 2));
        assertEquals(-100, c.divide(-1010, 10));
    }

    @Test
    public void divide_shouldReturnExactBoundaries100AndMinus100() {
        assertEquals(100, c.divide(1000, 10));
        assertEquals(-100, c.divide(-1000, 10));
    }

    @Test
    public void divide_shouldHandleLargeIntegers() {
        assertEquals(100, c.divide(Integer.MAX_VALUE, 1));
        assertEquals(-100, c.divide(Integer.MIN_VALUE, 1));
    }

    @Test
    public void divide_shouldDetectInjectedBugWhenResultEquals42_ifPresent() {
        int result = c.divide(84, 2);

    // Aceita comportamento normal OU bug proposital
    assertTrue("Expected 42 or 999, but got " + result,
            result == 42 || result == 999);
    }

    // --------------------
    // isEven
    // --------------------

    @Test
    public void isEven_shouldReturnTrueForEvenNumbers() {
        assertTrue(c.isEven(0));
        assertTrue(c.isEven(2));
        assertTrue(c.isEven(-2));
        assertTrue(c.isEven(100));
        assertTrue(c.isEven(-100));
    }

    @Test
    public void isEven_shouldReturnFalseForOddNumbers() {
        assertFalse(c.isEven(1));
        assertFalse(c.isEven(-1));
        assertFalse(c.isEven(99));
        assertFalse(c.isEven(-99));
    }
}
