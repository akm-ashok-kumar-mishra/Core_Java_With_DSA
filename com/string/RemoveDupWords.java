package com.string;

public class RemoveDupWords {
	public static void main(String[] args) {
		String s = "java is very very easy java";
		String res = "";
		String[] str = s.split(" ");
		for (int i = 0; i < str.length; i++) {
			if (!res.contains(str[i]))
				res += str[i] + " ";
		}
		System.out.println(res.trim());
	}
}
