package com.calculator;

public class calci {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {

        calci c = new calci();

        System.out.println("Simple Calculator");

        System.out.println("Addition: " + c.add(5, 3));

        System.out.println("Subtraction: " + c.subtract(5, 3));
    }
}