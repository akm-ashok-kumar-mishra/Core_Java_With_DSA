package com.ArrayProg.Two_D;

public class RemoveDuplicates {

	public static void main(String[] args) {
		int[] arr = { 10, 20, 10, 30, 20, 40, 30 };
		int n = arr.length;

		System.out.println("Original Array:");
		for (int i = 0; i < n; i++) {
			System.out.print(arr[i] + " ");
		}

		System.out.println("\n\nArray after removing duplicates:");

		for (int i = 0; i < n; i++) {
			boolean isDuplicate = false;

			for (int j = 0; j < i; j++) {
				if (arr[i] == arr[j]) {
					isDuplicate = true;
					break;
				}
			}

			if (!isDuplicate) {
				System.out.print(arr[i] + " ");
			}
		}
	}
}
