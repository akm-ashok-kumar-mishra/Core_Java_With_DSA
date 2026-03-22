package com.CollectionFrame;

import java.util.Arrays;
import java.util.List;

public class Demo {
	public static void main(String[] args) {
		List l = Arrays.asList(10,20,30,40,50);
//		System.out.println(l);//[10, 20, 30, 40, 50]
		
		//for(int i=0;i<l.size();i++)
			//System.out.println(l.get(i));
		for(Object n : l)
			System.out.println(n);
		
		
			

		
	}
}
