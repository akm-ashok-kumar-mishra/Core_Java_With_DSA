package com.string;

import java.util.Scanner;

public class SubstringPallindrome {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter String :");
		String s = scn.nextLine();
		// String s = "malayalam";
		for (int i = 0; i < s.length(); i++) {
			for (int j = i + 3; j < s.length(); j++) {
				String str = s.substring(i, j);
				if (isPallindrome(str))
					System.out.println(str);
			}
		}
	}

	public static boolean isPallindrome(String s) {
		int i = 0;
		int j = s.length() - 1;
		while (i < j) {
			if (s.charAt(i) != s.charAt(j)) {
				return false;
			}
			i++;
			j--;
		}
		return true;
	}

}
