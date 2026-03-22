package com.DSA;

public class UserProgArrayList {

	public static void main(String[] args) {
		ArrayList list = new ArrayList();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);
		list.add(60);
		list.add(70);
		list.add(80);
		list.addIndex(15, 1);
//		System.out.println(list.contains(30));

//		list.addIndex(99, 2);
		list.remove(1);
//		System.out.println(list.contains(90));
		list.display();

	}

}
