package com.contructor;

public class Student2 {

	String sname;
	int sid;
	String course;

	Student2() {
		sname = "Mahesh";
		sid = 101;
		course = "Java";

	}

	public static void main(String[] args) {
		Student2 s = new Student2();
		System.out.println(s.course);
		System.out.println(s.sname);
		System.out.println(s.sid);

	}

}
