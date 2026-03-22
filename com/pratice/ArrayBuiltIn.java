package com.pratice;

import java.util.Arrays;

public class ArrayBuiltIn {
	public static void main(String[] args) {
		int[] arr = { 9, 7, 6, 8, 5, 4, 3 };
		Arrays.sort(arr);
		for (int i = 0; i < arr.length; i++)
			System.out.println(arr[i]);

	}

}
