package com.Cloning;

class Address {
	String city;

	Address(String city) {
		this.city = city;
	}
}

class Student implements Cloneable {
	int id;
	String name;
	Address address;

	public Student(int id, String name, Address address) {

		this.id = id;
		this.name = name;
		this.address = address;
	}

//	Shallow Clone
	public Object clone() throws CloneNotSupportedException {
		return super.clone();

	}
}

public class ShallowClone {
	public static void main(String[] args) throws CloneNotSupportedException {
		Address a1 = new Address("Bangalore");
		Student s1 = new Student(101, "Ashok", a1);
		Student s2 = (Student) s1.clone();// Shallow Clone
		s2.address.city = "Delhi";
		System.out.println(s1.address.city);// Delhi
		System.out.println(s2.address.city);// Delhi

	}

}
