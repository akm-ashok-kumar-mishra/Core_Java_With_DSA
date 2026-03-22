package com.CollectionFrame;

import java.util.ArrayList;
import java.util.List;

public class Test {
	public static void main(String[] args) {
		List a = new ArrayList();
		a.add(10);
		a.add(20);
		a.add(30);
		a.add(4.0);
		a.add(true);
		a.add('s');
		a.add(7.7f);
		a.add("java");

		List b = new ArrayList();
		b.addAll(a);
		b.add(50);
		b.add(60);
		b.add(70);
//		System.out.println(a.size());//8

//		System.out.println(b.contains(70));// true
		b.remove("java");
//			System.out.println(b);//[10, 20, 30, 4.0, true, s, 7.7, 50, 60, 70]
		b.removeAll(a);
//			System.out.println(b);//[50, 60, 70]
		b.retainAll(a);
//		System.out.println(b);//[]

		System.out.println(b.containsAll(a));// false
		System.out.println(a);// [10, 20, 30, 4.0, true, s, 7.7, java]
		System.out.println(b);// []
//		System.out.println(a.isEmpty());//false
//		System.out.println(b.isEmpty());//true

	}

}
