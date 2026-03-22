package com.tightcoupling;

class Engine {
	void start() {
		System.out.println("Engine Started");
	}
}

class Car {
	Engine engine = new Engine();

	void drive() {
		engine.start();
		System.out.println("Car Is Moving");
	}
}

public class Main {
	public static void main(String[] args) {
		Car car = new Car();
		car.drive();
	}

}
