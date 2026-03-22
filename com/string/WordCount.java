package com.string;

import java.util.Scanner;

public class WordCount {
	public static void main(String[] args) {
		System.out.println("Enter The Word : ");
		Scanner scn = new Scanner(System.in);
		String s = scn.nextLine();
		int count = 0;
		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i) == ' ' && s.charAt(i + 1) != ' ') {
				count++;

			}

		}
		System.out.println("Number Of Word Is : " + (count + 1));
	}

}
