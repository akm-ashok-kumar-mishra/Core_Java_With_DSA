package com.Oops.obj;

public class A {
	int j;

	public static void main(String[] args) {
		A a = new A();
		A a1 = new A();
		a.j = 10;
		System.out.println(a.j);// 10
		System.out.println(a1.j);// 0 because value not initialize

	}
}
