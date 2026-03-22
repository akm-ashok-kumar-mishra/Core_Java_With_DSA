package com.ArrayProg;

import java.util.Arrays;

public class ShiftZeroRightSide {
	public static void main(String[] args) {
		int[] a = { 3, 0, 2, 0, 5, 0, 7 };
		int[] b = new int[a.length];
		int count = 0;
		for (int i = 0; i < a.length; i++) {
			if (a[i] != 0) {
				b[count] = a[i];
				count++;
			}
		}
		System.out.println(Arrays.toString(b));
	}
}
