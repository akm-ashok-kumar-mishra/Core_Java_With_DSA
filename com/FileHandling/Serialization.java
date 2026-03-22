package com.FileHandling;


import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Serialization {
	public static void main(String[] args) throws IOException {

		Student s1 = new Student("Lipu", 22, 1);
		FileOutputStream f = new FileOutputStream("C:\\Lipu\\lipu\\A.txt");
		try (ObjectOutputStream o = new ObjectOutputStream(f)) {
			o.writeObject(s1);
			System.out.println("Serialization Done");
		}

	}

}
