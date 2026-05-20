package com.contructor;

public class Student {

	//static method
	 void display(){
		System.out.println("Student object created");

	}
	//no-arg constructor
	Student(){
		System.out.println("Car is created");
	}

	//main method
	public static void main(String[] args) {
		Student s = new Student();
		s.display();
	}


}
