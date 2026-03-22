package com.numberprogram;

import java.util.Scanner;

public class AutomorphicNum {
	public static void main(String[] args) {
		System.out.println("Enter a Number");
		Scanner scn = new Scanner(System.in);

		int n = scn.nextInt();
		int sq = n * n;
		boolean flag = true;

		while (n > 0) {
			if (n % 10 != sq % 10) {
				flag = false;
				break;
			}

			n = n / 10;
			sq = sq / 10;
		}

		if (flag) {
			System.out.println("It is an automorphic Number");
		} else
			System.out.println(" It is Not an automorphic number");
	}

}
