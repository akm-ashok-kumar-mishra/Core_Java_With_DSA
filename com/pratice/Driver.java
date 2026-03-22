package com.pratice;

class School {
	public void name() {
		System.out.println("Techno School");
	}

}

class Principal  {

	private School school = new School();

	public void nameOfSchool() {
		school.name();
	}
}

public class Driver {
	public static void main(String[] args) {
		Principal principal = new Principal();
		principal.nameOfSchool();
	}

}
