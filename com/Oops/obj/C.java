package com.Oops.obj;

public class C {
	
	int i;
	static int j;
	static {
		System.out.println("static executed");
		j=10;
		System.out.println("j= "+j);
		
	}
	{
		System.out.println("non-static block executed");
		i=30;
		System.out.println("i= "+i);
		j=50;
		System.out.println("j inita. by non-static block : "+j);
	}
	public static void main(String[] args) {
		System.out.println("main started");
		C c = new C();
		
		System.out.println("main ended");
		
	}

}
