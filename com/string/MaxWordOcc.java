package com.string;

public class MaxWordOcc {

	public static void main(String[] args) {

		String s = "java is easy java java";

		String[] arr = s.split(" ");

		int maxCount = 0;
		String maxWord = "";

		// Outer loop for each word
		for (int i = 0; i < arr.length; i++) {

			int count = 0;

			// Inner loop to count same word
			for (int j = 0; j < arr.length; j++) {

				if (arr[i].equals(arr[j])) {
					count++;
				}
			}

			// Check maximum
			if (count > maxCount) {
				maxCount = count;
				maxWord = arr[i];
			}
		}

		System.out.println("Maximum occurring word: " + maxWord);
		System.out.println("Count: " + maxCount);
	}
}