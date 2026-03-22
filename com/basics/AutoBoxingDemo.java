package com.basics;

public class AutoBoxingDemo {
	public static void main(String[] args) {
		int a = 10;
		Integer i = new Integer(a); // Explicitly
		Integer ii = a; // Autoboxing (Integer ii = Integer.valueOf(a))
		System.out.println(a);
		System.out.println(i);
		System.out.println(ii);
	}

}
