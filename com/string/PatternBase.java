package com.string;

import java.util.Scanner;

public class PatternBase {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter String : ");
		String s = scn.nextLine();
		// String s = "jspider";
		// String s1 = "Ram";
		char[] ch = s.toCharArray();
		String res = "";
		for (int i = 0; i < 1; i++) {
			for (int j = 0; j < ch.length; j++) {
				res += "" + ch[j];
				System.out.println(res);
			}
		}

	
	}
}
