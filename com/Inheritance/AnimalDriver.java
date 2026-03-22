package com.Inheritance;

class Animal {
	void eat() {
		System.out.println("Eating");

	}
}

class Dog extends Animal {
//	void eat1() {
//		
//	System.out.println("Dog is Eating");
//	}

}

class cat extends Dog {
//	void eat2() {
//		System.out.println("Cat is Eating");
//	}

}

public class AnimalDriver {
	public static void main(String[] args) {
		Dog d = new Dog();
		d.eat();

	}

}
