package com.numberprogram;

import java.util.Scanner;

public class BinToDec {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter Binary Number : ");
		int bin = scn.nextInt();
		int dec = 0;
		int i = 1;
		while (bin > 0) {
			int temp = bin % 10;
			dec = i * temp + dec;
			i = i * 2;
			bin = bin / 10;
		}
		System.out.println("Decimal Number = : " + dec);
		scn.close();
		
	}

}
