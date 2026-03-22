package com.string;

import java.util.Scanner;

public class ConsonentTo_ {
  
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter a String");
		String s = scn.nextLine();
		char[] ch = s.toCharArray();
		int i = 0;
		String res = "";

		while (i < ch.length) {
			if (ch[i] != 'A' && ch[i] != 'E' && ch[i] != 'I' && ch[i] != 'O' && ch[i] != 'U' && ch[i] != 'a'
					&& ch[i] != 'e' && ch[i] != 'i' && ch[i] != 'o' && ch[i] != 'u') {

				res += '_';
			}

			else {
				res += ch[i];
			}

			i++;
		}
		System.out.println(res);
			scn.close();
	}
}
