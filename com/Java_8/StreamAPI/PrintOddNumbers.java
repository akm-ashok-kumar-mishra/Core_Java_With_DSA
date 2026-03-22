package com.Java_8.StreamAPI;

import java.util.List;

public class PrintOddNumbers {
	public static void main(String[] args) {
		List<Integer> list = List.of(1, 2, 3, 4, 4, 6);
		List<Integer> res = list.stream().filter(i -> i % 2 != 0).toList();
		System.out.println(res);
	}

}
