package com.Java_8.StreamAPI;

import java.util.Arrays;
import java.util.List;

public class Demo2 {
	public static void main(String[] args) {
		List<String> l = Arrays.asList("Ram", "Sita", "amar", "Zeena", "Deena", "Beena", "Ram", "Sita", "Zeena");
		List<String> list = l.stream().distinct().map(i -> i.toLowerCase()).sorted().toList();
		System.out.println(list);
	}
}
