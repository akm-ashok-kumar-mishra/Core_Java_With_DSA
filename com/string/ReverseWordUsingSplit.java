package com.string;

public class ReverseWordUsingSplit {
	public static void main(String[] args) {
		String s = "java is easy";
		String [] str = s.split(" ");
		for(int i = str.length - 1; i >= 0; i--) {
			System.out.println(str[i] + " ");
		} 
	}

}
