package com.ArrayProg;

public class OddElementIndexSum {
	public static void main(String[] args) {
		int[] a = { 7, 3, 5, 6, 8, 2 };
		int sum = 0;
		for (int i = 0; i < a.length; i++) {
			if (i % 2 != 0)
				sum += a[i];
		}
		System.out.println(sum);
	}

}
