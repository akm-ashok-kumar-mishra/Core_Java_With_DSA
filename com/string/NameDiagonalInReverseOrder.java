package com.string;

public class NameDiagonalInReverseOrder {
	public static void main(String[] args) {
		String s = "Ashok Kumar ";
		String s1 = "Mishra";
		for (int i = s.length() - 1; i >= 0; i--) {
			for (int j = 0; j < (s.length() - 1 - i); j++) {
				System.out.print(" ");
			}
			System.out.println(s.charAt(i));
		}
		for (int i = s1.length() - 1; i >= 0; i--) {
			for (int j = 0; j < (s1.length() - 1 - i); j++) {
				System.out.print(" ");
			}
			System.out.println(s1.charAt(i));
		}
	}

}	
