package com.Oops.obj;

public class Test2 {
	int a = 10;

	public static void main(String[] args) {
		Test2 t = new Test2();
		t.a = 20;// re-initialize
		System.out.println(t.a);// 20
		Test2 t2 = t;// copying reference
		t2.a = 30;//
		System.out.println(t2.a);// 30
		System.out.println(t.a);// 30
	}

}
