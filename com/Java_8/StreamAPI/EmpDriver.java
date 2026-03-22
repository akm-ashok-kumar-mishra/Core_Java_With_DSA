package com.Java_8.StreamAPI;

import java.util.Arrays;
import java.util.List;

public class EmpDriver {
	public static void main(String[] args) {
		Emp e1 = new Emp("Ashok", 22, 'm');
		Emp e2 = new Emp("Sibani", 25, 'f');
		Emp e3 = new Emp("Babu", 22, 'm');
		Emp e4 = new Emp("Baunty", 18, 'm');
		Emp e5 = new Emp("Sambhu", 16, 'm');
		Emp e6 = new Emp("Smruti", 17, 'f');

		List<Emp> l = Arrays.asList(e1, e2, e3, e4, e5, e6);
		long count = l.stream().filter(i -> i.gender == 'f').count();
		System.out.println("Female count is : " + count);
		System.out.println("Male count is : " + (l.size() - count));

	}

}
