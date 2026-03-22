package com.comparable;

public class Mobile implements Comparable {
	String name;
	int ram;
	int rom;
	String color;

	public Mobile(String name, int ram, int rom, String color) {

		this.name = name;
		this.ram = ram;
		this.rom = rom;
		this.color = color;
	}

	@Override
	public String toString() {
		return "Mobile[name =" + name + ", ram = " + ram + " , rom = " + rom + ", color =" + color + "]";

	}

	@Override
	public int compareTo(Object o) {
		Mobile m = (Mobile) o;
		return this.color.compareTo(m.color);
	}

}
