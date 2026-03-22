package com.Java_8.LambdaExp;

import java.util.function.Function;

public class StringLength {
	public static void main(String[] args) {
	Function<String, Integer> f = s -> s.length();
	System.out.println(f.apply("java"));
	}

}
