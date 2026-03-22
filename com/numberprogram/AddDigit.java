package com.numberprogram;

import java.util.Scanner;

public class AddDigit {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("enter a number: ");
		int n = scn.nextInt();
		int sum = 0;
		while (n > 0) {
			sum += n % 10;
			n /= 10;
			if (n == 0 && sum > 9) {
				System.out.println("two digit sum = " + sum);
				n = sum;
				// break;
				sum = 0;
			}
		}
		System.out.println(sum);
//		System.out.println(n);
		scn.close();
	}

}
