package com.pratice;

public class Samosa {
//	Properties
	private String color;
	private String shape;
	private String type;
	private int price;
	
public Samosa(String color, String shape, String type, int price) {
	
		this.color = color;
		this.shape = shape;
		this.type = type;
		this.price = price;
	}

	//	Behaviours
	public void showDetail() {
		System.out.println("Samosa Color is : " + color);
		System.out.println("Samosa Price is : " + price);
		System.out.println("Shape : " + shape);
		System.out.println("Type : " + type);
	}

}
