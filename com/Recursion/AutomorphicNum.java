package com.Recursion;

public class AutomorphicNum {

	public static void main(String[] args) {
		int n = 6;

		System.out.println(isAutomorphic(n, n * n));
	}

	public static boolean isAutomorphic(int n, int sq) {
		if (n == 0)
			return true;
		if (n % 10 != sq % 10)
			return false;
		return isAutomorphic(n / 10, sq / 10);
	}
}