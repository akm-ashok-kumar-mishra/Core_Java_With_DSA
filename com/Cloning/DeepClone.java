package com.Cloning;

class Address1 {
	String city;

	public Address1(String city) {
		super();
		this.city = city;
	}

}

class Student1 implements Cloneable {
	int id;
	String name;
	Address1 address1;

	public Student1(int id, String name, Address1 address1) {
		super();
		this.id = id;
		this.name = name;
		this.address1 = address1;
	}
	
// Deep Clone
	public Student1 clone() throws CloneNotSupportedException {
		Student1 student1 = (Student1) super.clone();
		
//		Create new address object
		student1.address1 = new Address1(this.address1.city);
		return student1;
	}

}

public class DeepClone {
	public static void main(String[] args) throws CloneNotSupportedException {
		Address1 address1 = new Address1("Bangalore");
		Student1 student1 = new Student1(101, "Lipu", address1);
		Student1 student12 = student1.clone();// Deep clone
		student12.address1.city = "Delhi";
		System.out.println(student1.address1.city);
		System.out.println(student12.address1.city);

	}
}
