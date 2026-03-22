package com.ArrayProg;

public class MinArray {
	public static void main(String[] args) {
		int[] arr = { 6, 7, 8, 5, 4, 3, 2 };
		int min = arr[0];
		for (int a : arr) {
			if (a < min) {
				min = a;
			}
		}
		System.out.println(min);
	}

}
