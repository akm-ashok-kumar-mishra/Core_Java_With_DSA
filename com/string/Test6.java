package com.string;

public class Test6 {

	public static void main(String[] args) {
		String s = "Ram@1234T#";
		int uc = 0;
		int lc = 0;
		int n = 0;
		int m = 0;
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch >= 'a' && ch <= 'z') {
				lc++;

			} else if (ch >= 'A' && ch <= 'Z') {
				uc++;

			} else if (Character.isDigit(ch)) {
				n++;
			} else {
				m++;

			}

		}
		System.out.println(uc + "," + lc + "," + n + "," + m);
	}
}
