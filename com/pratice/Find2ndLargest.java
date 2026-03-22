package com.pratice;

import java.util.Comparator;
import java.util.List;

public class Find2ndLargest {
	public static void main(String[] args) {
		List<Integer> list = List.of(2,4,6,8);
		Integer i = list.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
		System.out.println(i);
	}

}
