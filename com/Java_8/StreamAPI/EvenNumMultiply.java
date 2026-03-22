package com.Java_8.StreamAPI;

import java.util.List;

public class EvenNumMultiply {
	public static void main(String[] args) {
		List<Integer>list = List.of(1,2,3,4,5);
		List<Integer>res = list.stream().filter(i -> i % 2 == 0).map(i -> i * 5).toList();
		System.out.println(res);
	}

}
