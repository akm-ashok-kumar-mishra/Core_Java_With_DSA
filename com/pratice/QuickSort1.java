package com.pratice;

import java.util.Arrays;

public class QuickSort1 {
	public static void sort(int[] a, int st, int end) {
		int i = st;
		int j = end;
		int pivot = (st + end) / 2;
		if (i < j) {
			while (a[i] < a[pivot])
				i++;
			while (a[j] > a[pivot])
				j--;
			if (i <= j) {
				int temp = a[i];
				a[i] = a[j];
				a[j] = temp;
				i++;
				j--;
			}
			sort(a, st, j);
			sort(a, i, end);

		}
	}

	public static void main(String[] args) {
		int[] a = { 5, 8, 7, 9, 4 };
		sort(a, 0, a.length - 1);
		System.out.println(Arrays.toString(a));
	}

}
