package com.basics;

public class UnBoxingDemo {

	public static void main(String[] args) {

		Integer i = new Integer(10); 
		int a = i.intValue();// Explicitly
		int aa = i;// Unboxing(int aa=i.intValue())

		System.out.println(a);
		System.out.println(i);
		System.out.println(aa);

	}

}
