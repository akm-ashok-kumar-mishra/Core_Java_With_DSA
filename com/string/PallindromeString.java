package com.string;

import java.util.Scanner;

public class PallindromeString {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter String s1 :");
		String s1 = scn.nextLine();
		System.out.println("Enter String s2 :");
		String s2 = scn.nextLine();
		System.out.println("Enter String s3 :");
		String s3 = scn.nextLine();

		System.out.println(isPallindromeString(s1));
		System.out.println(isPallindromeString(s2));
		System.out.println(isPallindromeString(s3));
	}

	public static boolean isPallindromeString(String s) {
		int i = 0;
		int j = s.length() - 1;
		while (i < j) {
			if (s.charAt(i) != s.charAt(j))
				return false;
			i++;
			j--;

		}
		return true;

	}

}
