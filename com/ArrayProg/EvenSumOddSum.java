package com.ArrayProg;

public class EvenSumOddSum {
	public static void main(String[] args) {
		int[] arr = { 6, 7, 8, 5, 4, 3, 2 };
		int se = 0;
		int so = 0;
		for (int a : arr) {
			if (a % 2 == 0) {
				se += a;
			} else {
				so += a;
			}

		}
		System.out.println(se);
		System.out.println(so);
	}

}
