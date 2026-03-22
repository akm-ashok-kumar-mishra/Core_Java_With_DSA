package com.Inheritance;

class C {
	void show1() {
		System.out.println("I am in class C");
	}
}

class D extends C {
	void show2() {
		System.out.println("I am in class D");
	}
}

class E extends D {
	void show3() {
		System.out.println("I am in class E");

	}
}

public class MultiLevelInheritance {

	public static void main(String[] args) {

		C c = new C();
		c.show1();
//		c.show2();
//		c.show3();

		D d = new D();
		d.show1();
		d.show2();
//		d.show3();

		E e = new E();
		e.show1();
		e.show2();
		e.show3();
	}

}
