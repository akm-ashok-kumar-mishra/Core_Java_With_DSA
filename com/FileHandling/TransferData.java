package com.FileHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class TransferData {
	public static void main(String[] args) throws IOException {
		FileReader f = new FileReader("C:\\Lipu\\lipu\\B.txt");
		FileWriter file = new FileWriter("C:\\Lipu\\lipu\\A.txt");
		BufferedReader br = new BufferedReader(f);
		String s = br.readLine();

		while (s != null) {
			file.write(s);
			

		}
		file.close();
		br.close();

	}

}
