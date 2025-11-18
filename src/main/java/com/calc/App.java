package com.calc;

public class App {

    public static int add(int a, int b) {
        return a + b;
    }
    public static int sub(int a, int b) {
        return a - b;
    }
    public static int mul(int a, int b) {
        return a * b;
    }
    public static int div(int a, int b) {
        return a / b;
    }

    public static void main(String[] args) {
        System.out.println("Add: " + add(10, 20));
        System.out.println("Sub: " + sub(20, 5));
        System.out.println("Mul: " + mul(5, 6));
        System.out.println("Div: " + div(50, 10));
    }
}
