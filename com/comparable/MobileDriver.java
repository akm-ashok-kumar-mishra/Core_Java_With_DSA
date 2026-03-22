package com.comparable;

import java.util.Arrays;

public class MobileDriver {
	public static void main(String[] args) {
		Mobile m1 = new Mobile("Nothing", 8, 128, "Black");
		Mobile m2 = new Mobile("Vivo", 4, 64, "White");
		Mobile m3 = new Mobile("Oppo", 16, 256, "Green");
		Mobile m4 = new Mobile("Apple", 8, 128, "Blue");

		Mobile[] m = { m1, m2, m3, m4 };
		Arrays.sort(m);
		for (Mobile n : m)
			System.out.println(n);
	}

}
