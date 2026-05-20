package com.stringhandling;

//string creation different ways
public class TestStrDemo1 {

	public static void main(String[] args) {
		// String literals
		String s = "Vcube";

		// String with new object
		String s1 = new String();
		String s2 = new String("mahesh is good boy");

		// String with re-assigning operator
		String s3 = s;

		// String with Concatenation operator
		String s4 = "Hello" + "batch70";

		System.out.println(s);
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s3);
		System.out.println(s4);

	}

}
