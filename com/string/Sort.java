package com.string;

import java.util.Scanner;

public class Sort {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter String :");
		String s = scn.nextLine();

//		String s = "jspiders";
		char[] ch = s.toCharArray();
		for (int i = 0; i < ch.length - 1; i++) {
			for (int j = i + 1; j < ch.length; j++) {
				if (ch[i] > ch[j]) {
					char temp = ch[i];
					ch[i] = ch[j];
					ch[j] = temp;
				}

			}
		}

		String str = new String(ch);
		System.out.println(str.trim());

	}
}
