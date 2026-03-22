package com.thiskeyword;

public class C {
	int id;
	String name;

//	public C(int id, String name) {
//		this.id = id;
//		this.name = name;
////		System.out.println("name : " +name +"\nId : "+id);
//
//	}
	

	public static void main(String[] args) {
		C c = new C(4, "Nru");
		C c1= new C();
		c1.display();
		c.display();
//		c.display(2, "ashok");
//		System.out.println("name : " + c.name + "\nId : " + c.id);
//		System.out.println("name : " + c1.name + "\nId : " + c1.id);

	}
	
	public void display() {
		System.out.println(this.name);
		System.out.println(this.id);
	}

public C(int id, String name) {
	this.id = id;
	this.name=name;
}

public C() {
	super();
}


}
