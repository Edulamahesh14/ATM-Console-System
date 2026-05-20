package com.oopsTask;

public class TestStudentDemo {

	public static void main(String[] args) {
		System.out.println("Main method called!!");

		Student s = new Student();

		// accessing data by using getter methods and object reference
		System.out.println(s.getStno());
		System.out.println(s.getStName());
		System.out.println(s.getmarks());

		// here accessing data from one class to another
		// Created Object in the main method and called one class from another class
//		Student s = new Student();
//		System.out.println(s.Stno);
//		System.out.println(s.StName);
//		System.out.println(s.marks);

	}

}
