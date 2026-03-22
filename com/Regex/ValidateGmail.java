package com.Regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ValidateGmail {
	public static void main(String[] args) {

		String exp = "[a-z][a-z0-9]+@gmail[.]com";
		String mail = "lipu7725@gmail.com";

		Pattern p = Pattern.compile(exp);
		Matcher m = p.matcher(mail);

		if (m.matches())
			System.out.println("Valid Mail");
		else
			System.out.println("Invalid Mail");
	}
}
