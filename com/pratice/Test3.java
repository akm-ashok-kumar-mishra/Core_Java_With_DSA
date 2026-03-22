package com.pratice;

public class Test3 {
	public static void main(String[] args) {
		try {
			int a = 10 / 0;

		} catch (Exception e) {// Parent class is must be last
			System.out.println("Exception");
		} catch (ArithmeticException e) {// Compilation error because Arithmetic Exception is child of Exception
			System.out.println("Arithmatic");

		}
	}

}
