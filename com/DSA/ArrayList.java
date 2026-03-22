package com.DSA;

public class ArrayList {
	Object[] o = new Object[10];
	int count = 0;

	public void add(Object ele) {
		if (count >= o.length)
			increase();
		o[count] = ele;
		count++;
	}

	public void addIndex(Object ele, int index) {
		if (count >= o.length)
			increase();
		if (index < 0 || index > size())
			throw new ArrayIndexOutOfBoundsException();
		for (int i = size(); i > index; i--)
			o[i] = o[i - 1];
		o[index] = ele;
		count++;

	}

	public void increase() {
		Object[] a = new Object[o.length + 5];
		for (int i = 0; i < o.length; i++)
			a[i] = o[i];
		o = a;
	}

	public int size() {
		return count;
	}

	public boolean isEmpty() {
		return count == 0;
	}

	public Object get(int index) {
		if (index < 0 || index >= size())
			throw new ArrayIndexOutOfBoundsException();
		return o[index];

	}

	public void set(Object ele, int index) {
		if (index < 0 || index >= size())
			throw new ArrayIndexOutOfBoundsException();
		o[index] = ele;
	}

	public void remove(int index) {
		if (index < 0 || index >= size())
			throw new ArrayIndexOutOfBoundsException();
		for (int i = index; i < size() - 1; i++)
			o[i] = o[i + 1];
		o[size() - 1] = null;
		count--;
	}

	public boolean contains(Object key) {
		for (int i = 0; i < size(); i++) {
			if (o[i] != null && o[i].equals(key)) {
				return true;

			}
		}
		return false;
	}

	public void display() {
		for (int i = 0; i < size(); i++) {
			System.out.println(get(i));
		}
	}

}
