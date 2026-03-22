package com.Recursion;

import java.util.Scanner;

public class Anagram_Recursion {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter First String :");
		String s1 = scn.nextLine();
		System.out.println("Enter Last String :");
		String s2 = scn.nextLine();
		// String s = "liste";
		// String s1 = "silet";
		System.out.println(isAnagram(s1, s2));
		scn.close();

	}

	public static boolean isAnagram(String s, String s1) {
		if (s.length() == 0 && s1.length() == 0)
			return true;
		if (s.length() != s1.length())
			return false;
		return isAnagram(s.replace(s.charAt(0) + "", ""), s1.replace(s.charAt(0) + "", ""));

	}

}
