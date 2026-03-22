package com.pratice;

public class AABBCC {
	public static void main(String[] args) {
		String s = "aabbcccddd";
		String res = "";
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			res += ch;
			if (s.contains(res))
				System.out.println(res);

		}

	}

}
