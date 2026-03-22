package com.numberprogram;

import java.util.Scanner;

public class ReverseNumber {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter Number : ");
		int n = scn.nextInt();

		while (n > 0) {
			int digit = n % 10;
			n = n / 10;

			System.out.print(digit);

		}
	}

}
