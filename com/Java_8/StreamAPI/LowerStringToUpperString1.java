package com.Java_8.StreamAPI;

import java.util.Arrays;
import java.util.List;

public class LowerStringToUpperString1 {
	public static void main(String[] args) {
		List<String> l = Arrays.asList("ashok");
		List<String> list = l.stream().map(i -> i.toUpperCase()).toList();
		System.out.println(list);
	}

}
