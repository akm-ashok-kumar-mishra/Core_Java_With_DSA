package com.loosecoupling;

interface Engine {
	void start();
}

class PetrolEngine implements Engine {
	public void start() {
		System.out.println("Petrol Engine Started");
	}
}

class ElectricEngine implements Engine {
	public void start() {
		System.out.println("Electric Engine Started");
	}
}

class Car {

	Engine engine;

	Car(Engine engine) {
		this.engine = engine;

	}

	void drive() {
		engine.start();
		System.out.println("Car Is Moving");
	}
}

public class Main {
	public static void main(String[] args) {
		Engine engine = new ElectricEngine();
		Car car = new Car(engine);
		car.drive();
	}

}
