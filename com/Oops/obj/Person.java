package com.Oops.obj;

public class Person {
	String name;
	int age;
	int id;
	static String ComName;

	public static void main(String[] args) {

		Person p2 = new Person();
		Person p1 = new Person();

		p1.name = "MSD";
		p1.age = 42;
		p1.id = 7;

		p2.name = "Virat";
		p2.age = 38;
		p2.id = 18;
		p2.ComName = "RCB";

		p1.ComName = "CSK";

		System.out.println(p1.name + "\n" + p1.age + "\n" + p1.id + "\n" + p1.ComName);
		System.out.println(p2.name + "\n" + p2.age + "\n" + p2.id + "\n" + p2.ComName);

	}
}
