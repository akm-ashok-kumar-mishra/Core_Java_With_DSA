package com.string;

public class NameDiagonal {
	public static void main(String[] args) {
		String s = "Ashok Kumar";
		String s1 = "Mishra";
		for (int i = 0; i < s.length(); i++) {
			for (int j = 0; j < i; j++) {
				System.out.print(" ");
			}
			System.out.println(s.charAt(i));
		}
		for (int i = 0; i < s1.length(); i++) {
			for (int j = 0; j < i; j++) {
				System.out.print(" ");
			}
			System.out.println(s1.charAt(i));
		}

	}

}
