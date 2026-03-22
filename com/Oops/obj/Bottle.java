package com.Oops.obj;

import java.util.Scanner;

public class Bottle {
	String name;
	double price;
	String color;
	boolean drink = true;

	public void drink() {
		if (drink) {
			System.out.println("Drinking Completed");
			drink = false;
		}

		else {
			System.out.println("Fill bottle");
		}
	}

	public void fill() {
		drink = true;
	}

	public void display() {
		System.out.println(name + "\n" + price + "\n" + color);
	}

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);

		Bottle b = new Bottle();
		System.out.println("Enter Bottle Name : ");
		b.name = scn.nextLine();
		System.out.println("Enter color : ");
		b.color = scn.nextLine();
		System.out.println("Enter Price :");
		b.price = scn.nextDouble();

//		b.name = "Kinley";
//		b.price = 20;
//		b.color = "White";
		b.display();
		b.drink();
		b.drink();
		b.fill();
		b.drink();
		scn.close();
	}

}
