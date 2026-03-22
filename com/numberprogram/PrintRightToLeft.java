package com.numberprogram;

import java.util.Scanner;

public class PrintRightToLeft {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter Number : ");
		int n = scn.nextInt();
		while (n > 0) {
			int lastdigit = n % 10;
			System.out.print(lastdigit);
			n /= 10;
		}
	}

}
