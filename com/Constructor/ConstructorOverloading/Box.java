package com.Constructor.ConstructorOverloading;

public class Box {
	int length;
	int breadth;
	int height;

	Box(int n) {
		length = n;
		breadth = n;
		height = n;

	}

	Box(int length, int breadth, int height) {
		this.length = length;
		this.breadth = breadth;
		this.height = height;

	}

	public void display() {
		System.out.println("Length = " + length);
		System.out.println("Breadth = " + breadth);
		System.out.println("Height = " + height);
	}

	public static void main(String[] args) {
		Box b1 = new Box(30);
		b1.display();
		Box b2 = new Box(20, 30, 40);
		b2.display();
	}
}
