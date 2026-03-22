package com.Java_8.LambdaExp;

import java.util.Arrays;
import java.util.function.Function;
import java.util.function.Predicate;

public class EvenNumberSquare {
	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
		int index = 0;
		int count = 0;
		Predicate<Integer> p = i -> i % 2 == 0;
		for (int n : a)
			if (p.test(n))
				count++;
		int[] b = new int[count];
		Function<Integer, Integer> f = i -> i * i;
		for (int n : a)
			if (p.test(n))
				b[index++] = f.apply(n);
		System.out.println(Arrays.toString(b));

	}

}
