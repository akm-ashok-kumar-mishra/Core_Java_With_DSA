package com.CollectionFrame;

import java.util.Stack;

public class Test2 {
	public static void main(String[] args) {
		Stack<String> s = new Stack<String>();
		s.push("Lipu");
		s.push("Ashok");
		s.push("Gunu");
		s.push("Sibani");

		while (!s.isEmpty())
			System.out.print(s.pop() + "\t");// Sibani Gunu Ashok Lipu

	}
}
