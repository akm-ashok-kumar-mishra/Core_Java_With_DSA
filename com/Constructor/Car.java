package com.Constructor;

public class Car {
	String color;
	int carNum;
	static int regNo = 1000;

	public Car(String color) {
		this.color = color;
		carNum = regNo++;

	}

	public static void main(String[] args) {
		Car c = new Car("Red");
		Car c1 = new Car("Grey");

		System.out.println(c.color + "\n" + c.carNum);
		System.out.println(c1.color + "\n" + c1.carNum);

	}

}
