package com.Java_8.StreamAPI;

import java.util.Arrays;
import java.util.List;

public class Demo {
	public static void main(String[] args) {
		List<Integer> l = Arrays.asList(1, 2, 3, 4, 5, 6, 7);
		List<Integer> list = l.stream().filter(i -> i % 2 == 0).toList();
		System.out.println(list);

	}

}
