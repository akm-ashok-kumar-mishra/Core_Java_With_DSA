package com.numberprogram;

import java.util.Scanner;

public class PrimeNum {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter a Num :");
		int n = scn.nextInt();
		boolean flag = true;
		for (int i = 2; i < n / 2; i++) {
			if (n % i == 0) {
				flag = false;
				break;
			}

		}
		if (flag && n >= 2) {
			System.out.println("Prime Num");
		} else {
			System.out.println("Not a Prime Num");
		}
		scn.close();
	}

}