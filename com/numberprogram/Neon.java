package com.numberprogram;

public class Neon {
	public static void main(String[] args) {
		int n = 9;
		int sq = n * n;
		int sum = 0;
		while (sq > 0) {
			sum = sum + sq % 10;
			sq = sq / 10;

		}

		if (n == sum) {
			System.out.println("Neon Number");
		} else {
			System.out.println("Not a neon number");
		}
	}

}
