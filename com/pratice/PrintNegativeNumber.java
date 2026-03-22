package com.pratice;

import java.util.Scanner;

public class PrintNegativeNumber {
	static void main() {
		Scanner scn = new Scanner(System.in);
		int n = scn.nextInt();
		System.out.println("Enter array size");
		int[] arr = new int[n];
		System.out.println("Enter array elements");
		for (int i = 0; i < n; i++)
			arr[i] = scn.nextInt();

//	        Print negative numbers
		for (int i = 0; i < n; i++)
			if (arr[i] < 0)
				System.out.println(arr[i]);

	}

}
