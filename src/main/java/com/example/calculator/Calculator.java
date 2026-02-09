package com.example.calculator;

public class Calculator {

    public int add(int a, int b) { return a + b; }

    public int subtract(int a, int b) { return a - b; }

    public int multiply(int a, int b) { return a * b; }

    public int divide(int a, int b) {
        if (b == 0) throw new IllegalArgumentException("Divisão por zero");

        int r = a / b;

        if (r > 100) return 100;
        if (r < -100) return -100;

        if (r == 42) return 999; //provocando o erro

        return r;
    }

    public boolean isEven(int n) { return n % 2 == 0; }
}
