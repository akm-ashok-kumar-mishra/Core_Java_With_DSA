package com.pratice;

import java.util.Scanner;

public class pallindromeString {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter string :");
		String s = scn.nextLine();
		String rev = "";

		for (int i = s.length() - 1; i >= 0; i--) {
			rev = rev + s.charAt(i);

		}
		if (s.equals(rev))
			System.out.println("Pallindrome String");
		else
			System.out.println("Not Pallindrome String");
	}

}
