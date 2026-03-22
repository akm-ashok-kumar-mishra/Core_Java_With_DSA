package com.FileHandling;

import java.io.FileOutputStream;
import java.io.IOException;

public class DataWrite {
	public static void main(String[] args) throws IOException {
		FileOutputStream f = new FileOutputStream("C:\\Lipu\\lipu\\B.txt");

		String s = "Lipu";
		byte[] b = s.getBytes();
		f.write(b);
		f.close();

	}

}
