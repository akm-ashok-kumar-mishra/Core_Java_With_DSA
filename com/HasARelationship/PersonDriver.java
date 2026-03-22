package com.HasARelationship;

class Person {
	String name;
	String city;
	Passport pass;

	Person(String name, String city, Passport pass) {
		this.name = name;
		this.city = city;
		this.pass = pass;
	}

	void showPersonDetails() {
		System.out.println("Name : " + name);
		System.out.println("City : " + city);
		System.out.println("Passport Details :-");
		System.out.println("PassportNumber : " + pass.number);
		System.out.println("PassportValidity : " + pass.validity);
	}

}

class Passport {
	String number;
	String validity;

	Passport(String number, String validity) {
		this.number = number;
		this.validity = validity;
	}

}

class PersonDriver {
	public static void main(String[] args) {
		Passport p1 = new Passport("100", "31-10-2000");
		Person pe1 = new Person("Lipu", "Palur", p1);
		pe1.showPersonDetails();
	}
}
