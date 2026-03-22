package com.Regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PassValidation {
	public static void main(String[] args) {
		String exp = "(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[^a-zA-Z0-9]).{4,8}";
		String pass = "Lip@123";

		Pattern p = Pattern.compile(exp);
		Matcher m = p.matcher(pass);

		if (m.matches())
			System.out.println("Valid Password");
		else
			System.out.println("Invalid Password ");

	}
}
