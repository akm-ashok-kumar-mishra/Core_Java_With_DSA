package com.string;

import java.util.Scanner;

public class RemoveDupCh {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter String :");
		String s1 = scn.nextLine();
		String s2 = "";
		for (int i = 0; i < s1.length(); i++) {
			char ch = s1.charAt(i);
			if (!s2.contains(ch + "")) {
				s2 += ch;
			}
		}
		System.out.println(s2);
	}

}
