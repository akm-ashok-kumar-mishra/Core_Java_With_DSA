package com.Constructor;

public class Circle {
	String color;
	int radius;

	public Circle(String color, int radius) { //Constructor
		this.color = color;
		this.radius = radius;
	}

	public void area() {  // Method
		double res = 3.14 * radius * radius;
		System.out.println(res);

	}

	public void perimeter() {
		double res = 2 * (3.14) * radius;
		System.out.println(res);

	}

	public void display() {
		System.out.println("Color = " + color);
		System.out.println("Radius = " + radius);

	}

	public static void main(String[] args) {
		Circle c1 = new Circle("Black", 80);
		c1.area();
		c1.perimeter();
		c1.display();

	}

}
