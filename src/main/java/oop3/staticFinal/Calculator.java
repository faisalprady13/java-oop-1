package oop3.staticFinal;

public class Calculator {

    static int add(int a, int b) {
        return a + b;
    }

    static int subtraction(int a, int b) {
        return a - b;
    }

    static int multiplication(int a, int b) {
        return a * b;
    }

    static float division(int a, int b) {
        if (b == 0)
            throw new IllegalArgumentException("Cannot divide by zero");
        return (float) a / b;
    }
}
