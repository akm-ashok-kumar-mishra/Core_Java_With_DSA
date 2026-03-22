package com.numberprogram;

import java.util.Scanner;

public class PrimeNumRange {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter Start num : ");
		int st = scn.nextInt();
		System.out.println("Enter End num : ");
		int end = scn.nextInt();
		for (int n = st; n <= end; n++) {
			if (isPrime(n))
				System.out.println(n + " ");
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
}
