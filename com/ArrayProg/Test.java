package com.ArrayProg;

public class Test {
	public static void main(String[] args) {
		int[] a = new int[5];
		a[0] = 10;
		a[1] = 20;
		a[2] = 30;
		a[3] = 40;
		a[4] = 50;
		// a[5]=60;//ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5

		// print reverse order -->
		for (int i = a.length - 1; i >= 0; i--) {
			System.out.println(a[i]);
		}
	}

}
