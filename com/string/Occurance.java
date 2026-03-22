package com.string;

import java.util.Scanner;

public class Occurance {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter String");
		String s1 = scn.nextLine();
		String s2 = "";
		while (s1.length() > 0) {
			char ch = s1.charAt(0);
			s2 = s1.replace(ch + "", "");
			System.out.println(ch + "=" + (s1.length() - s2.length()));
			s1 = s2;

		}
		scn.close();
	}

}
