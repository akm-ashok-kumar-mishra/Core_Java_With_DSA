package com.Recursion;

public class FibonacciSeries {

    public static void main(String[] args) {
        int nth = 10;
        System.out.println("10th Fibonacci number is: " + getFibonacci(nth));

        int count = 10;
        System.out.println("Fibonacci series up to " + count + " terms:");
        printFibonacciSeries(0, 1, count);
    }

    
    public static int getFibonacci(int n) {
        if (n == 0 || n == 1)
            return n;
        return getFibonacci(n - 1) + getFibonacci(n - 2);
    }

   
    public static void printFibonacciSeries(int first, int second, int count) {
        if (count == 0)
            return;
        System.out.print(first + " ");
        printFibonacciSeries(second, first + second, count - 1);
    }
}