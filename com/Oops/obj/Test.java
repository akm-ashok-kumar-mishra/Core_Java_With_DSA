package com.Oops.obj;

public class Test {
	static int a = 10;
	int b = 20;

	public static void main(String[] args) {
		Test t = new Test();
		Test t1 = new Test();
		t.a = 20;
		t.b = 30;
		t1.a = 40;// static variable can store common values on multiple object
		t1.b = 50;
		System.out.println(t.a + "\n" + t.b);// 40 30
		System.out.println(t1.a + "\n" + t1.b);// 40 50

	}

}
