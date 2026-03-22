package com.Constructor.ConstructorOverloading;

public class A {
	A() {
		System.out.println("A()-cons");
	}

	A(int i) {
		System.out.println("A(int i) : " + i);
	}

	A(int i, int j) {
		System.out.println("A(int i , int j) : " + i + " , " + j);
	}

	public static void main(String[] args) {
		new A();
		new A(10);
		new A(30, 20);

	}

}
