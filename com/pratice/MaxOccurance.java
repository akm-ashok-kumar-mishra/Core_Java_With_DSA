package com.pratice;

import java.util.Scanner;

public class MaxOccurance {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter String :");
		String s = scn.nextLine();
		int [] arr = new int[126];
		for(int i =0;i<s.length();i++) {
			arr[s.charAt(i)]=arr[s.charAt(i)]+1;
		}
		int max = -1;
		char c =' ';
		for(int i=0;i<s.length();i++) {
			if(max<arr[s.charAt(i)]) {
				max = arr[s.charAt(i)];
				c=s.charAt(i);
			}
		}
		System.out.println(c);
	}

}
