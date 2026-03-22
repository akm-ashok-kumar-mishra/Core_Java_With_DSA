package com.basics;

import java.util.Scanner;

public class StrongNum {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter Num :");
		int n = scn.nextInt();
		int m = n;
		int sum = 0;
		while (n > 0) {
			int d = n % 10;
			int fact = 1;
			for (int i = 1; i <= d; i++) {
				fact *= i;

			}
			sum += fact;
			n /= 10;

		}
		if (m == sum) {
			System.out.println("Strong num");

		} else {
			System.out.println("Not a Strong Num");
		}
		scn.close();
	}

}
