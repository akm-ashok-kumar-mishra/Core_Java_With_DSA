package com.FileHandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class WriteData {
	public static void main(String[] args) throws IOException {
		
		// File file = new File("C:\\Lipu\\lipu\\A.txt");
//		File file1 = new File("C:\\Lipu\\lipu\\B.txt");
		// System.out.println(file.renameTo(file1));
		// System.out.println(file.mkdir());//create a folder
//		System.out.println(file.createNewFile());//create a file
		
		
		File file1 = new File("C:\\Lipu\\lipu\\B.txt");

		FileWriter f = new FileWriter(file1);
		if (file1.canWrite()) {

			f.write("Jspiders\n");
			f.write("Qspiders\n");
			f.write("pyspiders\n");
			f.write("prospiders\n");
		} else
			System.out.println("Can't Write...");
		f.close();

	}

}
