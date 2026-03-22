package com.Oops.obj;

public class Block {
	int a;
	static int b;

	{
		System.out.println("Non static Block executed ");
		a = 20;
		System.out.println(a);

	}
	static {
		System.out.println("Static Block Executed");
		b = 20;
		System.out.println(b);
	}

	public void m1() {
		int c = a + b;
		System.out.println("m1 is executing");
		System.out.println(c);
	}

	public static void main(String[] args) {
		System.out.println("main start");
		Block b1 = new Block();
		b1.m1();

		System.out.println("main ends");

	}

}
