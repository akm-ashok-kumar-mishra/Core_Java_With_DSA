package com.string;

public class Contains {
	public static void main(String[] args) {
		String s = "Apple".toUpperCase();
		String s1 = "Ball".toUpperCase();
		String res = "";
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (s1.contains("" + ch)) {
				res = res + ch;
			}
		}
		
		System.out.println(res);

	}
}
