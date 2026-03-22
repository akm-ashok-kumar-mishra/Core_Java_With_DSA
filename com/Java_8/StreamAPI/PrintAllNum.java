package com.Java_8.StreamAPI;

import java.util.Arrays;
import java.util.List;

public class PrintAllNum {
	public static void main(String[] args) {
		List<Integer> list = List.of(10, 20, 30, 40,40,50,50);
		List<Integer> result = list.stream().distinct().toList();
		System.out.println(result);
	}

}
