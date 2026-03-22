package com.DSA;

public class UserProgLink {
	public static void main(String[] args) {
		LinkedList l = new LinkedList();
//		l.add(10);
//		l.add(20);
//		l.add(30);
//		l.add(40);
//		l.add(50);
//		l.rotateclock(4);
		// l.rotateClock(4);
		// l.rotateAntiClock(4);
		// l.swapNodes(20, 50);
		// l.Removelast();
		l.display();

		System.out.println("===========");
		System.out.println(l.findMiddle(l.head).ele);
		System.out.println(l.get(3));
		l.set(1, 15);
		l.addFirst(8);
		l.addIndex(3, 25);
		l.addLast(55);
		l.removeFirst();
		l.removeLast();
		l.remove(4);
		System.out.println("===========");
		l.display();

		System.out.println("===========");
		l.displayRev();
		System.out.println(l.contains(30));

		System.out.println(l.size());
		System.out.println(l.isEmpty());
	}
}