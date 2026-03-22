package com.Regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Demo2 {
	public static void main(String[] args) {
		String exp = "[abc]b";
		String s = "aabcbedba";

		Pattern p = Pattern.compile(exp);
		Matcher m = p.matcher(s);

		while (m.find())
			System.out.println(m.group());
		
		
		
	

	}
}
