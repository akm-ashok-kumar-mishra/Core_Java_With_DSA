package com.string;

import java.util.Scanner;

public class SecondMaxChar {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter String :");
		String s1 = scn.nextLine();
//		String s1 = "aaaaabbbbcccdde";
		String s2 = "";
		char max1char = ' ';
		char max2char = ' ';
		int max1 = 0;
		int max2 = 0;
		while (s1.length() > 0) {
			char ch = s1.charAt(0);
			s2 = s1.replace(ch + "", "");
			int count = s1.length() - s2.length();
			if (count > max1) {
				max2 = max1;
				max2char = max1char;
				max1 = count;
				max1char = ch;
			} else if (count > max2 && count != max1) {
				max2 = count;
				max2char = ch;
			}
			s1 = s2;

		}
		System.out.println(max2char + "=" + max2);

	}

}
