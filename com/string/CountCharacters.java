package com.string;

import java.util.Scanner;

public class CountCharacters {
	public static void main(String[] args) {
		System.out.println("Enter The String : ");
		Scanner scn = new Scanner(System.in);
		String s = scn.nextLine();
//		String s = "aaabbcccc";
		String result = "";

		int count = 1;

		for (int i = 1; i < s.length(); i++) {
			if (s.charAt(i) == s.charAt(i - 1)) {
				count++;
			} else {
				result = result + count + s.charAt(i - 1);
				count = 1;
			}
		}

		// for last character group
		result = result + count + s.charAt(s.length() - 1);

		System.out.println(result);
	}
}
