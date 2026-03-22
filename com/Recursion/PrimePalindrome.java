package com.Recursion;

public class PrimePalindrome {

    public static void main(String[] args) {
        int num = 11;

        if (isPalindrome(num) && isPrime(num, 2)) {
            System.out.println(num + " is a Prime Palindrome.");
        } else {
            System.out.println(num + " is NOT a Prime Palindrome.");
        }
    }

    
    public static boolean isPalindrome(int n) {
        return n == reverse(n, 0);
    }

    public static int reverse(int n, int rev) {
        if (n == 0) {
            return rev;
        }
        return reverse(n / 10, rev * 10 + n % 10);
    }

  
    public static boolean isPrime(int n, int i) {
        if (n <= 1) {
            return false;
        }
        if (i * i > n) {
            return true;
        }
        if (n % i == 0) {
            return false;
        }
        return isPrime(n, i + 1);
    }
}
