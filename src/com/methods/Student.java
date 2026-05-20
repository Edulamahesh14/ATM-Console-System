package com.methods;

public class Student {
	int marks;
	void showMarks() {
		System.out.println("Marks:"+marks);
	}

	public static void main(String[] args) {
		System.out.println("Main method called!");
		Student s = new Student();
		s.marks=85;
		s.showMarks();
	}

}
