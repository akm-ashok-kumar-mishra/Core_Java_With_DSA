package com.string;

public class Permutation {
	public static void main(String[] args) {
		String s = "abc";
		isPermutation(s, 0, s.length() - 1);
	}

	public static void isPermutation(String s, int st, int end) {
		if (st == end) {
			System.out.println(s);
			return;
		}
		for (int i = st; i <= end; i++) {
			String s1 = Swap(s, st, i);
			isPermutation(s1, st + 1, end);
		}
	}

	public static String Swap(String s, int i, int j) {
		char[] ch = s.toCharArray();
		char temp = ch[i];
		ch[i] = ch[j];
		ch[j] = temp;
		return new String(ch);// to convert char array to string
	}

}
