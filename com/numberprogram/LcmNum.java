package com.numberprogram;

import java.util.Scanner;

public class LcmNum {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter First Num :");
		int a = scn.nextInt();
		System.out.println("Enter Second Num :");
		int b = scn.nextInt();
		int n = a > b ? a : b;

		while (true) {
			if (n % a == 0 && n % b == 0) {
				System.out.println("LCM Of Two Nums = " + n);
				break;

			}
			++n;

		}
			scn.close();
	}

}
