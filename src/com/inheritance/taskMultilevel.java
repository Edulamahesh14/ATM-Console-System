package com.inheritance;

class Person1 {
	String name;

	String showPerson() {
		return "mahesh";
	}
}

class Teacher1 extends Person1 {
	String subject;

	String showTeacher() {
		return "Science";
	}
}

class MathTeacher1 extends Teacher1 {

	int experience;

	int showMathTeacher() {
		return 4;
	}
}

public class taskMultilevel {

	public static void main(String[] args) {
//		MathTeacher mt = new MathTeacher();
//		System.out.println(mt.showMathTeacher());
//		System.out.println(mt.showPerson());
//		System.out.println(mt.showTeacher());

		MathTeacher1 mt = new MathTeacher1();
		System.out.println(mt.showMathTeacher());
		System.out.println(mt.showPerson());
		System.out.println(mt.showTeacher());
	}

}
