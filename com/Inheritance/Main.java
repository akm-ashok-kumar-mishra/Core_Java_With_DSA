package com.Inheritance;

class Parent {
	void show() {
		System.out.println("Parent Class");
	}
}

class Child extends Parent {
	@Override
	void show() {
		System.out.println("Child class");
	}
}

public class Main {
	public static void main(String[] args) {

		Parent p = new Child();
		p.show();// Late Binding
	}

}
