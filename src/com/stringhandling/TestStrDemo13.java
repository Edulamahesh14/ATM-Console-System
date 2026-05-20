package com.stringhandling;

public class TestStrDemo13 {

	public static void main(String[] args) {

		String st1 = null;
		String st2 = "";
		String st3 = " ";
//		System.out.println(st1.isEmpty());
		System.out.println(st2.isEmpty());
		System.out.println(st3.isEmpty());

		System.out.println(st2.isBlank());
		System.out.println(st3.isBlank());

		System.out.println();

		String s1 = "Java";
		String s2 = "Java";

		String s3 = new String("Java");
		String s4 = new String("Java");

		s3 = s3.intern();// heap memory object converted to scp

		System.out.println(s1 == s2);
		System.out.println(s3 == s4);
		System.out.println(s2 == s3);

		String s = "Java is simple in Vcube software solutions";
		System.out.println(s.indexOf('a'));
		System.out.println(s.indexOf("in"));

		System.out.println(s.indexOf('a', 4));// from next index
		System.out.println(s.indexOf("so", 25));// next index

	}

}
