package com.string;

public class CountPairs {

	public static void main(String[] args) {
		String s = "aaaaa";
		String key = "aaa";
		int count = 0;
		for (int i = 0; i < s.length(); i++) {
			for (int j = i + 3; j <= s.length(); j++) {
				if (s.substring(i, j).equals(key)) {
					count++;
					i += key.length();
				}
			}
		}
		System.out.println(count);
	}
}
