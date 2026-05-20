package com.stringhandling;

public class TestStrDemo8 {

	public static void main(String[] args) {
		String s = "Abhi";
		System.out.println(s.codePointAt(1));
		System.out.println(s.codePointBefore(1));
		System.out.println(s.codePointCount(0, 3));

		String s1 = "Adhi";
		System.out.println(s.compareTo(s1));

		String s2 = "JAVA";
		String s3 = "Java is simple";
		System.out.println(s2.compareTo(s3));

	}

}
