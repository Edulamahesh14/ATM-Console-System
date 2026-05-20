package com.methods;

public class Student1 {
	String name;
	int marks1;
	int marks2;
	int marks3;
	int total;
	int average;

	Student1(String name, int marks1, int marks2, int marks3) {
		this.name = name;
		this.marks1 = marks1;
		this.marks2 = marks2;
		this.marks3 = marks3;
		total = marks1 + marks2 + marks3;
		average = (total / 3);
		System.out.println("Parameterized constructor called");
	}

	public static void main(String[] args) {
		System.out.println("Main method is Started");
		Student1 t1 = new Student1("mahesh", 22, 22, 33);

		t1.show();
		System.out.println("Main method ended");
	}

	void show() {
		System.out.println("Student name:" + name);
		System.out.println("Marks1:" + marks1);
		System.out.println("Marks2:" + marks2);
		System.out.println("Marks3:" + marks3);
		System.out.println("Calculate the total marks:" + total);
		System.out.println("Calculate the average marks:" + average);
	}

}
