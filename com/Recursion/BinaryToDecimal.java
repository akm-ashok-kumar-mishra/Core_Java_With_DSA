package com.Recursion;

public class BinaryToDecimal {
	
	

	    public static void main(String[] args) {
	        int binary = 11101;
	        int decimal = convertToDecimal(binary, 0);
	        System.out.println("Decimal of " + binary + " is: " + decimal);
	    }

	    public static int convertToDecimal(int binary, int power) {
	        if (binary == 0) {
	            return 0;
	        }
	        int lastDigit = binary % 10;
	        return (lastDigit * (int)Math.pow(2, power)) + convertToDecimal(binary / 10, power + 1);
	    }
	}


