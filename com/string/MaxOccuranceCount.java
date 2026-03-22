package com.string;

import java.util.Scanner;

public class MaxOccuranceCount {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter String :");
		String s1 = scn.nextLine();
		// String s1="aaabbccc";
		String s2 = "";
		char maxchar = 1;
		int maxcount = 0;
		while (s1.length() > 0) {
			char ch = s1.charAt(0);
			s2 = s1.replace(ch + "", "");
			int count = s1.length() - s2.length();
			if (count > maxcount) {
				maxcount = count;
				maxchar = ch;
			}
			s1 = s2;
		}
		System.out.println(maxchar + "=" + maxcount);
		scn.close();

	}

}
