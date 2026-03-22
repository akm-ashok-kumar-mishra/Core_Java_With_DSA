package com.Java_8.StreamAPI;

import java.util.List;

public class FindNums {
	public static void main(String[] args) {
		List<Integer>list = List.of(10,11,20,25,15);
		List<Integer> res = list.stream().filter(i -> i < 20).toList();
		System.out.println(res);
	}

}
