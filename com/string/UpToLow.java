package com.string;

import java.util.Scanner;

public class UpToLow {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter String :");
		String s = scn.nextLine();
//		String s = "Java";
		char[] ch = s.toCharArray();
		for (int i = 0; i < s.length(); i++) {
			if (ch[i] >= 'A' && ch[i] <= 'Z')
				ch[i] += 32;
			else if (ch[i] >= 'a' && ch[i] <= 'z')
				ch[i] -= 32;

		}
		System.out.println(s);
		System.out.println(ch);
	}

}
