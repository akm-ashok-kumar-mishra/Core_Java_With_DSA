package com.Recursion;

public class DecimalToBinary {

    public static void main(String[] args) {
        int decimal = 13;
        System.out.print("Binary of " + decimal + " is: ");
        convertToBinary(decimal);
    }

    public static void convertToBinary(int n) {
        if (n == 0) {
            return;
        }
        convertToBinary(n / 2);
        System.out.print(n % 2);
    }
}
