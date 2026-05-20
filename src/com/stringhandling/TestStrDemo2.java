package com.stringhandling;

public class TestStrDemo2 {

	public static void main(String[] args) {
		// one object created
		String s = "Vcube";// one

		// two objects created
		String s1 = new String("Vcube");// two

		// two objects created
		String s2 = "kbhp"; // one
		String s3 = new String("kbhp");// one

		String s4 = "mahesh";
		s4 = "Arjun";
		String s5 = "Venkat";
		String s6 = "mahesh";

		String s7 = new String("mahesh");

		int a = 100;
		int b = 100;
		System.out.println(a == b);// true

		System.out.println(s4 == s6);// true
		System.out.println(s4 == s7);// false

		System.out.println(s4.equals(s6));// true
		System.out.println(s4.equals(s7));// true

	}

}
