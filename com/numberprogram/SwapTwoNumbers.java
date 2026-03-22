package com.numberprogram;

import java.util.Scanner;

public class SwapTwoNumbers {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter First Number : ");
		int a = scn.nextInt();
		System.out.println("Enter Last Number : ");
		int b = scn.nextInt();
		int temp = a;
		a = b;
		b = temp;
		System.out.println("After Swapping : a = " + a + " b = " + b);

	}

}
