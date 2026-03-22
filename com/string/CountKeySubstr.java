package com.string;

public class CountKeySubstr {

	public static void main(String[] args) {
		String s = "banana";
		System.out.println(pair(s, "an", 3));
	}

	public static int pair(String s, String key, int count) {
		for (int i = 0; i < s.length(); i++) {
			for (int j = i + 2; j <= s.length(); j++) {
				if (s.substring(i, j).equals(key))
					count++;
			}
		}
		return count;
	}
}
