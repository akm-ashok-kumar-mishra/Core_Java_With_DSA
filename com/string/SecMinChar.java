package com.string;

import java.util.Scanner;

public class SecMinChar {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter String :");
		String s1 = scn.nextLine();
//		String s1 = "aaaaabbbbcccdde";
		String s2 = "";
		char min1char = ' ';
		char min2char = ' ';
		int min1 = s1.length();
		int min2 = s1.length();
		while (s1.length() > 0) {
			char ch = s1.charAt(0);
			s2 = s1.replace(ch + "", "");
			int count = s1.length() - s2.length();
			if (count < min1) {
				min2 = min1;
				min2char = min1char;
				min1 = count;
				min1char = ch;
			} else if (count < min2 && count != min1) {
				min2 = count;
				min2char = ch;
			}
			s1 = s2;

		}
		System.out.println(min2char + "=" + min2);

	}

}
