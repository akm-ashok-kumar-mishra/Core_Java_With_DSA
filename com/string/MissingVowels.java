package com.string;

import java.util.Scanner;

public class MissingVowels {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter Vowels :");
		String str = scn.nextLine();
		System.out.println("Enter String :");
		String s = scn.nextLine();
		// String str = "aeiouAEIOU";
		// String s = "India";
		String res = "";
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (!s.contains(ch + "")) {
				res += ch;
			}
		}
		System.out.println(res);
		scn.close();
	}
}
