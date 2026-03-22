package com.Oops.obj;

public class Animal {

	int age;
	String color;

//	void eat() {
//		System.out.println("I am eating");
//	}

	public static void main(String[] args) {
		Animal a = new Animal();
//		System.out.println(a.age = 10);
//		System.out.println(a.color = "black");;
//		a.eat();
		System.out.println(a);// com.Oops.obj.Animal@36baf30c
		System.out.println(a.hashCode());// 918221580
	}

}
