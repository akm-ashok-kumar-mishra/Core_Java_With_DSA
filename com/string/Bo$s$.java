package com.string;

import java.util.Scanner;

public class Bo$s$ {
//convert the 2nd consecutive char to $-------

	public static void main(String[] args) {

		Scanner scn = new Scanner(System.in);
		System.out.println("Enter a string : ");
		String s = scn.nextLine();

//		 String s ="Boss";
//		 String s1 ="Bossss";
		s = s.toLowerCase();
		char[] ch = s.toCharArray();
		int i = 0;
		while (i < ch.length) {
			while (i + 1 < ch.length && ch[i] == ch[i + 1]) {
				ch[i + 1] = '$';
			}
			i++;
		}
		String res = new String(ch);
		System.out.println(res);
		scn.close();
	}

}
