package com.Java_8.StreamAPI;

import java.util.Arrays;
import java.util.List;

public class LowerStringToUpperString {
	public static void main(String[] args) {
		List<String> l = Arrays.asList("ashok", "ram", "ayvak", "arjun");
		List<String> list = l.stream().filter(i -> i.contains("a")).map(i -> i.toUpperCase()).toList();
		System.out.println(list);
	}

}
