package com.string;

import java.util.Scanner;

public class Panagram {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter String :");
		String s = scn.nextLine();
		// String s = "a quick Brown fox Jumps over the lazy Dog";
		System.out.println(isPanagram(s));
	}

	public static boolean isPanagram(String s) {
		s = s.toLowerCase();
		if (s.length() < 26) {
			return false;
		}
		for (char ch = 'a'; ch <= 'z'; ch++) {
			if (!s.contains(ch + "")) {
				return false;
			}
		}
		return true;

	}
}
