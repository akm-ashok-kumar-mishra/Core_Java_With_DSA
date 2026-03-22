package com.ArrayProg;

import java.util.Arrays;

public class ShiftZeroLeftSide {
	public static void main(String[] args) {
		int[] a = { 3, 0, 2, 0, 5, 0, 7 };
		int[] b = new int[a.length];
		int count = a.length - 1;
		for (int i = a.length - 1; i >= 0; i--) {
			if (a[i] != 0) {
				b[count] = a[i];
				count--;
			}
		}
		System.out.println(Arrays.toString(b));
	}
}
