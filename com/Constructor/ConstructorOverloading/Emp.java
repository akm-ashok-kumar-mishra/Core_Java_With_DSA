package com.Constructor.ConstructorOverloading;

public class Emp {
	String name;
	int id;
	int age;

	Emp(String name) {
		this.name = name;

	}

	Emp(String name, int id) {
		this.name = name;
		this.id = id;

	}

	Emp(String name, int id, int age) {
		this.name = name;
		this.age = age;
		this.id = id;
	}

	public void display() {
		System.out.println("Name Is " + name);
		System.out.println("Id Is " + id);
		System.out.println("Age Is " + age);
	}

	public static void main(String[] args) {
		Emp e1 = new Emp("Ashok");
		e1.display();
		Emp e2 = new Emp("Deepak", 10);
		e2.display();
		Emp e3 = new Emp("Asutosh", 10, 21);
		e3.display();

	}
}
