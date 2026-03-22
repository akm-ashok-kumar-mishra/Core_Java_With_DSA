package com.CollectionFrame;

import java.util.ArrayDeque;
import java.util.Queue;

public class Test4 {
	public static void main(String[] args) {
		Queue<Character>q = new ArrayDeque<Character>();
		q.add('R');
		q.add('A');
		q.add('D');
		q.add('H');
		q.add('A');
		while (!q.isEmpty()) {
			System.out.println(q.poll());
			
		}
		
	}

}
