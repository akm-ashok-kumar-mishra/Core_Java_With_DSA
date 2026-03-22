package com.HasARelationship;

class Employee {
	int id;
	String name;
	Address addr;

	Employee(int id, String name, Address addr) {
		this.id = id;
		this.name = name;
		this.addr = addr;
	}

	void show() {
		System.out.println("EmployeeId : " + id);
		System.out.println("EmployeeName : " + name);
		System.out.println("Employee Address");
		System.out.println("EmployeeLocation : " + addr.location);
		System.out.println("EmployeeCity : " + addr.city);
		System.out.println("EmployeeState : " + addr.state);

	}

}

class Address {
	String location;
	String city;
	String state;

	Address(String location, String city, String state) {
		this.location = location;
		this.city = city;
		this.state = state;
	}

}

public class OneToOne {
	public static void main(String[] args) {
		Address ad = new Address("Palur", "Ctpr", "Odisha");
		Employee e1 = new Employee(1, "Lipu", ad);
		e1.show();
		Address ad1 = new Address("Palur", "Ctpr", "Odisha");
		Employee e2 = new Employee(1, "Lipu", ad1);
		System.out.println("-------------------------------");
		e1.show();
	}

}
