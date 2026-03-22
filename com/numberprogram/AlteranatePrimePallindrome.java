package com.numberprogram;

import java.util.Scanner;

public class AlteranatePrimePallindrome {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter First Number : ");
		int st = scn.nextInt();
		System.out.println("Enter Second Number :");
		int end = scn.nextInt();
		int count = 0;
		for (int num = st; num <= end; num++) {
			if (isPrime(num) && isPallindrome(num)) {
				count++;
				if (count % 2 != 0)
					System.out.println(num);
			}


		}
			scn.close();
	}

	public static boolean isPrime(int n) {

		if (n < 2)
			return false;
		for (int i = 2; i <= n / 2; i++) {
			if (n % i == 0)
				return false;
		}
		return true;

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
