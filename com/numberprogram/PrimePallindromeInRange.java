package com.numberprogram;

import java.util.Scanner;

public class PrimePallindromeInRange {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);

		System.out.println("enter a  start number: ");
		int stRange = scn.nextInt();
		System.out.println("enter a  final number: ");
		int finRange = scn.nextInt();

		for (int i = stRange; i <= finRange; i++) {
			int n = i;
			int temp = n;
			int rev = 0;
			while (n > 0) {
				int digit = n % 10;
				rev = (rev * 10) + digit;
				n /= 10;
			}
			if (rev == temp) {
				boolean flag = true;
				for (int j = 2; j <= (rev / 2); j++) {
					if (rev % j == 0) {
						flag = false;
						break;
					}
				}
				if (rev > 1 && flag) {
					System.out.println(rev + " is a prime-pallindrome number");
				}
			}
		}

		scn.close();

	}

}
