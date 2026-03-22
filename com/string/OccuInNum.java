package com.string;

import java.util.Scanner;

public class OccuInNum {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter String :");
		String s = scn.nextLine();

		// String s = "Hello World";
		char[] a = s.toCharArray();
		for (int i = 0; i < s.length(); i++) {
			if (a[i] >= '0' && a[i] <= '9')
				continue;
			int count = 49;
			for (int j = i + 1; j < s.length(); j++) {
				if (a[i] == a[j]) {
					count++;
					a[j] = (char) count;
				}
			}
			if (count >= 50) {
				a[i] = '1';
			}
		}
		System.out.println(a);

	}

}
