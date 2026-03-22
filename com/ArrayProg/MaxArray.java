package com.ArrayProg;

public class MaxArray {
	public static void main(String[] args) {

		int[] arr = { 6, 7, 8, 5, 4, 3, 2 };
		int max = 0;
		for (int a : arr) {
			if (a > max) {
				max = a;

			}

		}
		System.out.println(max);
	}

}
