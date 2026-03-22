package com.basics;

public class NarrowingDemo1 {
	public static void main(String[] args) {
		int n1 = 130;
		byte n2 = (byte) n1; // narrowing
		System.out.println(n2); // -126
	}

}
