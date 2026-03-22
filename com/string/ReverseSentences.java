package com.string;

import java.util.Scanner;

public class ReverseSentences {
	public static void main(String[] args) {

		Scanner scn = new Scanner(System.in);
		System.out.println("Enter String : ");
		String s = scn.nextLine();
		char[] ch = s.toCharArray();
		int i = 0;

		String res = "";
		String temp = "";
		while (i < ch.length) {

			if (ch[i] == ' ') {
				res = " " + temp + res;
				temp = "";

			} else {
				temp += ch[i];

			}

			i++;

		}
		// System.out.println("temp= "+ temp);
		res = temp + res;
		System.out.println(res);
		scn.close();
	}
}
