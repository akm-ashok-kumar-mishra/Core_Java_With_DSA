package com.numberprogram;

import java.util.Scanner;

public class MaxOfThreeNums {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter 1st Num : ");
		int a = scn.nextInt();
		System.out.println("Enter 2nd Num : ");
		int b = scn.nextInt();
		System.out.println("Enter 3rd Num : ");
		int c = scn.nextInt();
		if (a >= b && a >= c)
			System.out.println(a + " Is Biggest");
		else if (b >= a && b >= c)
			System.out.println(b + " Is Biggest");
		else
			System.out.println(c + " Is Biggest");
		scn.close();
	}

}
