package com.Recursion;

public class BinarySearch {
	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5, 6 };
		System.out.println(search(arr, 4, 0, arr.length - 1));

	}

	public static int search(int[] arr, int key, int st, int end) {
		if (st > end)
			return -1;
		int mid = (st + end) / 2;
		if (arr[mid] == key)
			return mid;
		else if (arr[mid] < key) {
			return search(arr, key, mid + 1, end);
		} else
			return search(arr, key, st, mid - 1);
	}

}
