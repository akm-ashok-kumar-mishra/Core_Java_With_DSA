package com.pratice;

import java.util.Scanner;

public class ArrangeString {
	public static void main(String[] args) {
		System.out.println("Enter The String");
		Scanner scn = new Scanner(System.in);
		String s = scn.nextLine();
		String letter = "";
		String digit = "";
		String specialchar = "";

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch >= '0' && ch <= '9') {
				digit = digit + ch;

			}

			else if (ch >= 'A' && ch <= 'Z' || ch >= 'a' && ch <= 'z') {
				letter = letter + ch;

			} else
				specialchar = specialchar + ch;

		}
		System.out.println(digit + specialchar + letter);
	}

}
