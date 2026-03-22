package com.Recursion;

public class Test1 {
	public static void main(String[] args) {
		m1(1);

	}

	public static void m1(int i) {
		if (i > 2)
			return;
		m1(i + 1);
		System.out.println(i);
		m1(i + 1);
		System.out.println(i);
	}
}
