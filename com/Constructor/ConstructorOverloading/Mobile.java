package com.Constructor.ConstructorOverloading;

public class Mobile {
	String name;
	int ram;
	int rom;
	String color;

	Mobile(String name, int ram) {
		this.name = name;
		this.ram = ram;

	}

	Mobile(String name, int ram, int rom) {
		this.name = name;
		this.ram = ram;
		this.rom = rom;
	}

	Mobile(String name, int ram, int rom, String color) {
		this.name = name;
		this.ram = ram;
		this.rom = rom;
		this.color = color;
	}

	public void display() {
		System.out.println("Name = " + name);
		System.out.println("Ram = " + ram);
		System.out.println("Rom = " + rom);
		System.out.println("Color = " + color);
	}
	
	 	public static void main(String[] args) {
			Mobile m1 = new Mobile("Oppo", 4);
			m1.display();
			Mobile m2 = new Mobile("Realme", 6, 64);
			m2.display();
			Mobile m3 = new Mobile("Nothing ", 8, 128, "Black");
			m3.display();
		}

}
