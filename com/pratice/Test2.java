package com.pratice;

public class Test2 {
	public static void main(String[] args) {
//		try {
//			System.out.println("try Block");//O/P=Try Block , Finally Block
//			return;
//		} finally {
//			System.out.println("Finally Block");
//
//		}

		System.out.println(test());
	}

	static int test() {
		try {
			return 10;
		} finally {
			return 20;
		}
	}

}
