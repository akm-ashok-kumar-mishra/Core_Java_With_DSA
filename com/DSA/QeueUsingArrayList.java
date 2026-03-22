package com.DSA;

public class QeueUsingArrayList {

	Object[] o = new Object[10];
	int count = 0;

	public void increse() {
		Object[] a = new Object[o.length + 5];
		for (int i = 0; i < o.length; i++)
			a[i] = o[i];
		      o = a;
	}

	public void push(Object ele) {
		if (count == o.length)
			increse();
		o[count] = ele;
		count++;
	}

	public int size() {
		return count;
	}

	public void pop() {
		for (int i = 0; i < size(); i++) {
			o[i] = o[i + 1];

		}
		count--;
	}

	public Object peek() {
		return o[0];
	}

	public boolean contains(Object ele) {
		for (int i = 0; i < size(); i++) {
			if (o[i].equals(ele))
				return true;
		}
		return false;

	}
}
