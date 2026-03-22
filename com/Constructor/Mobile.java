package com.Constructor;

import java.util.Scanner;

public class Mobile {
	String name;
	double price;
	double age;
	double exchangeVal = 0;

	public Mobile(String name, double price, double age) {
		this.name = name;
		this.price = price;
		this.age = age;
	}

	public void calPrice() {
		double exPrice = this.price - (this.price * ((this.age * 5) / 100));
		System.out.println("Your original price : " + this.price + "\n" + "your resale price is : " + exPrice + "rs");

	}

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("how old is your mobile(in year) : ");
		Mobile m1 = new Mobile("iphone15", 50000.0, scn.nextInt());
		m1.calPrice();
		System.out.println("how old is your mobile(in year) : ");
		Mobile m2 = new Mobile("oppo reno 14 ", 34000.0, scn.nextInt());
		m2.calPrice();
		scn.close();

	}

}
