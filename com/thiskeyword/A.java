package com.thiskeyword;

public class A {
	int i;
	int j;

	public void m1(int i, int j) {
		this.i = i;
		this.j = j;
		System.out.println(i + "\t" + j);
		System.out.println(this.i + "\t" + this.j);
	}

	public static void main(String[] args) {
		A a = new A();
		a.i = 100;
		a.j = 200;
		a.m1(20, 30);
		A a2 = new A();
		a2.m1(40, 50);
		a2.i = 30;
		a2.j = 40;

	}
}
