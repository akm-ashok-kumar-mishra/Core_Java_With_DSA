package com.string;

import java.util.Scanner;

public class SumOfNums {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter String :");
		String s = scn.nextLine();
//		String s = "Ram@123";
		int sum = 0;
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch >= '0' && ch <= '9')
				sum += ch - '0';
		}
		System.out.println(sum);
		scn.close();
	}
}
