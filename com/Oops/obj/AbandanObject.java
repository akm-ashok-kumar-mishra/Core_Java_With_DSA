package com.Oops.obj;

public class AbandanObject {
	int i;

	public static void main(String[] args) {
		AbandanObject a = new AbandanObject();// normal object
		new AbandanObject().i = 100;// abandan object
		System.out.println(new AbandanObject().i);// 0

	}
}
