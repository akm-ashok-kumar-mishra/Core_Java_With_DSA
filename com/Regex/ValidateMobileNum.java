
package com.Regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ValidateMobileNum {
	public static void main(String[] args) {
		String exp = "[6789][0-9]{9}";
		String num = "8018227844";
		Pattern p = Pattern.compile(exp);
		Matcher m = p.matcher(num);

		if (m.matches())
			System.out.println("Valid Mobile Num");
		else
			System.out.println("Invalid Mobile Num");
	}

}
