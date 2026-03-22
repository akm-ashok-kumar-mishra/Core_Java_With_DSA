package com.comparator;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class MobileDriver {
	 
	public static Comparator get() {
		Scanner scn = new Scanner(System.in);
		System.out.println("1.SortByName\n2.SortByRam\n3.SortByRom\n4.SortByColor\n5.None");
		System.out.println("Enter Number : ");
		int n = scn.nextInt();
		if (n == 1)
			return new SortByName();
		else if (n == 2)
			return new SortByRam();
		else if (n == 3)
			return new SortByRom();
		else if (n == 4)
			return new SortByColor();
		else
			System.out.println("Invalid");
		return null;

	}

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);

		Mobile m1 = new Mobile("Nothing", 8, 128, "Black");
		Mobile m2 = new Mobile("Vivo", 6, 64, "Blue");
		Mobile m3 = new Mobile("Oppo", 4, 64, "Red");
		Mobile m4 = new Mobile("Samsaung", 2, 32, "Black");
		Mobile[] m = { m1, m2, m3, m4 };
		Arrays.sort(m, get());
		for (Mobile n : m)
			System.out.println(n);

	}

}
