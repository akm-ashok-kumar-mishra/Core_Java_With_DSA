package com.numberprogram;

import java.util.Scanner;

public class DecToBin {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter Number : ");
		int dec = scn.nextInt();
		int bin = 0;
		int i = 1;
		while (dec > 0) {
			int temp = dec % 2;
			bin = temp * i + bin;
			i = i * 10;
			dec = dec / 2;
		}
		System.out.println( "Binary Number = " + bin);
		scn.close();
	}

}
