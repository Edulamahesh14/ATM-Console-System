package com.contructor;

public class Student1 {
	String name;
	int marks;

	Student1(String name, int marks){
		this.name=name;
		this.marks= marks;
		System.out.println("Parameterized constructor called");
	}

	Student1(Student1 s){
		this.name=s.name;
		this.marks= s.marks;
		System.out.println("Copy constructor called");
	}
	public static void main(String[] args) {
		Student1 s1 = new Student1("Rahul", 80);
		Student1 s2 = new Student1(s1);
		Student1 s3 = new Student1(s1);
		s2.marks = 21;
		s3.name="krishna";

		System.out.println(s1.name + " " + s1.marks);
		System.out.println(s2.name + " " + s2.marks);
		System.out.println(s3.name + " " + s3.marks);

	}

}
