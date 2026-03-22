package com.HasARelationship;

class Student {
	String name;
	String id;
	Courses[] course;

	public Student(String name, String id, Courses[] course) {
		this.name = name;
		this.id = id;
		this.course = course;
	}

}

class Courses {
	String branch;
	String coursename;

	public Courses(String branch, String coursename) {
		super();
		this.branch = branch;
		this.coursename = coursename;
	}

}

public class OneToMany {
	public static void main(String[] args) {
		Courses c1 = new Courses("CSE", "Java");
		Courses c2 =  new Courses("ME", "C");
		Courses[] courses = {c1,c2};
			System.out.println(courses);
	}

}
