
package com.basics;

public class Variables {
	int a = 100;// Non Static or instance variable
	static int b = 200;// static variable

	void sum() {
		int c = 300;// Local variable
		int f = 400;
		System.out.println(c + f);
		System.out.println(a+b);

	}

	void mul() {
		int d = 100;// local variable
		/*
		 * int e = d+c;//local variable , CTE because c is local variable of sum()
		 * method. we can't use mul()method.
		 */
		int e = a + d;
		System.out.println(e);
		 
		
	}

	static void divide() {
		int rollno = 181;// local variable
		// int res=a;//CTE because a is a nonstatic variable.
		int res = rollno + b;
		System.out.println(res);
		

	}

	public void display() {
		Variables v = new Variables();
		v.sum();
		v.mul();
		v.divide();
	}

	public static void main(String[] args) {
		Variables v1 = new Variables();
		v1.display();

	}
}