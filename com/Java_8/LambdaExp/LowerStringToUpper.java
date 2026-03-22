package com.Java_8.LambdaExp;

import java.util.function.Function;
import java.util.function.Predicate;

public class LowerStringToUpper {
	String[] s = { "ashok", "Lipu", "Rajesh", "alok" };
	Predicate<String> p = i -> i.contains("a");
	Function<String, String> f = i -> i.toUpperCase();

}
