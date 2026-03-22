package com.Factory_Method;

import java.util.Scanner;

class Book {
	String name;
	String author;
	double price;

	public static Book getBook() {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter Book Details :");
		Book b = new Book();
		b.name = scn.nextLine();
		b.author = scn.nextLine();
		b.price = scn.nextDouble();

		return b;
		
	}
	 
	

	public void display() {
		System.out.println("Book Name = " + name);
		System.out.println("Author name = " + author);
		System.out.println("Price = " + price);

	}
}

public class BookDriver {
	public static void main(String[] args) {
		Book b1 = Book.getBook();
		Book b2 = Book.getBook();
		b1.display();
		b2.display();
		
		
	}

}
