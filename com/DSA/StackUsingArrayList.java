package com.DSA;

public class StackUsingArrayList {

	Object[] o = new Object[10];
	int count = 0;

	public void push(Object ele) {
		if (count >= o.length)
			increase();
		o[count++] = ele;
	}

	public void increase() {
		Object[] a = new Object[o.length];
		for (int i = 0; i < o.length; i++)
			a[i] = o[i];
		o = a;

	}

	public Object pop() {
		Object key = o[size() - 1];
		for (int i = 0; i < size(); i++) {
			o[i] = o[i + 1];
		}
		count--;
		return key;
	}

	public int size() {
		return count;
	}

	public boolean isEmpty() {
		return count == 0;

	}

}