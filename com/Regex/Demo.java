package com.Regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Demo {
	public static void main(String[] args) {
		String exp = "a.";
		String s = "abcaefar";

		Pattern p = Pattern.compile(exp);
		Matcher m = p.matcher(s);

		System.out.println(m.find());
		System.out.println(m.find());
		System.out.println(m.find());
		System.out.println(m.find());

	
	}

}
