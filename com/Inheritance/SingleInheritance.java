package com.Inheritance;

class A {
	void show() {
		System.out.println("I am in class A");

	}
}

class B extends A {
	void show1() {
		System.out.println("I am in class B");
	}
}

public class SingleInheritance {
	public static void main(String[] args) {
		A a = new A();
		a.show();
		B b = new B();
		b.show1();
		b.show();
	}

}
