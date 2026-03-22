package com.numberprogram;

import java.util.Scanner;

public class Pallindrome {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter a Num : ");
		int n = scn.nextInt();
		System.out.println(isPallindrome(n));
		scn.close();
		

	}

	public static boolean isPallindrome(int n) {
		int rev = 0;
		int temp = n;
		while (n > 0) {
			rev = rev * 10 + n % 10;
			n /= 10;
		}
		return temp == rev;

	}

}
