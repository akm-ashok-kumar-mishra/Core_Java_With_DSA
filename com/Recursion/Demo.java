package com.Recursion;

public class Demo {
	public static void main(String[] args) {
		a(1);

	}

	public static void a(int i) {
		if (i > 3)
			return;
		i++;
		a(i + 1);
		System.out.println(i);
	}

}
