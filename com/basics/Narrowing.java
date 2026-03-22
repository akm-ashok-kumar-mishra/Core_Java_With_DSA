package com.basics;

public class Narrowing {

	public static void main(String[] args) {
		// int n1 = 10;
		// byte b2 = (byte) n1;// narrowing
		int n1 = 10;
		short s2 = (byte) n1;
		System.out.println(s2);
	}

}
