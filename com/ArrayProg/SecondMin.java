package com.ArrayProg;
public class SecondMin {

	public static void main(String[] args) {
		int[] arr = { 2, 4, 6, 8, 7 };
		int min1 = Integer.MAX_VALUE;
		int min2 = Integer.MAX_VALUE;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] < min1) {
				min2 = min1;
				min1 = arr[i];

			} else if (arr[i] < min2 && arr[i] != min1) {
				min2 = arr[i];
			}
		}
		System.out.println(min2);

	}
}
