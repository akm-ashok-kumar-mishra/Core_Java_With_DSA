package com.basics;

public class AA {
	static int a;
	static int b;
	int c;
	public static void main(String[] args) 
	{
		AA.a = 10;
		AA.b = 20;
		AA a = new AA();
		a.c = 40;
		
		System.out.println(AA.a);
		System.out.println(AA.b);
		System.out.println(a.c);
	}
}
