package com.string;

public class Test8 {

	public static void main(String[] args) {
		String s = "Ram@1234567#";
		String uc = "";
		String lc = "";
		String n = "";
		String sp = "";
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch > 'A' && ch < 'Z') {
				uc += ch;

			} else if (ch > 'a' && ch < 'z') {
				lc += ch;

			} else if (Character.isDigit(ch)) {
				n += ch;
			} else {
				sp += ch;
			}

		}
		System.out.println(uc + lc + n + sp);
	}
}
