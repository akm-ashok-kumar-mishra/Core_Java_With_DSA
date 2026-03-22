package com.FileHandling;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Deserialization {
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		FileInputStream f = new FileInputStream("C:\\Lipu\\lipu\\A.txt");
		try (ObjectInputStream o = new ObjectInputStream(f)) {

			Student s = (Student) o.readObject();
			System.out.println(s);
		}

	}

}
