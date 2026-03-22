package com.basics;

public class Widening {

	public static void main(String[] args) {
		byte b1 = 10;
		byte b2 = 20;
		int b =  (b1 + b1);//Widening
		System.out.println(b);
	}

}
