package com.numberprogram;

import java.util.Scanner;

public class HcfNumber {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter First Number :");
		int a = scn.nextInt();
		System.out.println("Enter Second Number");
		int b = scn.nextInt();
		int n = a < b ? a : b;

		while (true) {
			if (a % n == 0 && b % n == 0) {
				System.out.println("HCF Of Two Num = " + n);
				break;
			}
			--n;
		}
		scn.close();

	}

}
