package com.string;

import java.util.Scanner;

public class ReverseWordsWithoutUsingSplit {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter String :");
		String s = scn.nextLine();
		// String s = "java is very easy";
		int i = 0;
		int j = 0;
		String res = "";
		while (j < s.length()) {
			while (j < s.length() && s.charAt(j) != ' ')
				j++;
			int k = j - 1;
			while (k >= i) {
				res += s.charAt(k);
				k--;

			}
			res += " ";
			j++;
			i = j;

		}
		System.out.println(res);

	}

}
