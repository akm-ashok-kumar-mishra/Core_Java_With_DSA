package com.string;

import java.util.Scanner;

public class UniqueChar {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter String :");
		String s = scn.nextLine();
//		String s="java";
		char[]ch=s.toCharArray();
		String res="";
		for(int i=0;i<ch.length;i++) {
			if(ch[i]=='\u0000')
			{
				continue;
			}
			boolean flag = false;
			for(int j=i+1;j<ch.length;j++)
			{
				if(ch[i] == ch[j])
				{
					 ch[j] = '\u0000';
                      flag = true;					 
				}
			}
			if(flag)
			{
				ch[i]='\u0000';
			}
			else
			{
				res+=ch[i];
			}
		}
		System.out.println(res);
	}

}
