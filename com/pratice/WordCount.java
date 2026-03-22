package com.pratice;

import java.util.Scanner;

public class WordCount {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter String :");
		String s = scn.nextLine();
		int count = 0;
		boolean flag = true;
		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i) == ' ') {
				flag = true;
			} else if (flag) {
				flag = false;
				count++;
			}
		}
		System.out.println(count);
	}

}
