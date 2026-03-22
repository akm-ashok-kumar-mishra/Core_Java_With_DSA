package com.string;

import java.util.Scanner;

public class VowelTo_ {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter a String : ");
		String s = scn.nextLine();
		// String s = "java is easy";
		// String s1 = "java";
		scn.close();
          s=s.toLowerCase();
		char[] ch = s.toCharArray();
		int i = 0;
		String res = "";
		int count = 0;
		while (i < ch.length) {
			if (ch[i] == 'a' || ch[i] == 'e' || ch[i] == 'i' || ch[i] == 'o' || ch[i] == 'u') {
				res += '_';
				count++;

			}


			 else {

				res += ch[i];
			}
			i++;
		}
		if (count >= 3)
			System.out.println(res);
		else
			System.out.println(s);
	}

}
