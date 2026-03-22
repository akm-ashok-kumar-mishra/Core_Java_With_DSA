package com.numberprogram;

import java.util.Scanner;

public class AlternateFibonacciSeriesRange {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter Start Number : ");
		int st = scn.nextInt();
		System.out.println("Enter End Number : ");
		int end = scn.nextInt();
		int a = 0;
		int b = 1;
		int count = 0;
		while (a < end) {
			if (count % 2 == 0 && a > st)
				System.out.println(a);

			int c = a + b;
			a = b;
			b = c;
			count++;
		}
			scn.close();
	}

}
