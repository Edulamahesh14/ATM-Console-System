package com.stringhandling;

import java.util.Scanner;

public class TestStrDemo17 {

	public static void main(String[] args) {
//beginIndex the beginning index, inclusive.
//endIndex the ending index, exclusive.
		String s1 = "J2SE J2SE";
		System.out.println(s1.substring(0, 6));// return string

		CharSequence c = s1.subSequence(0, 6);
		System.out.println(c);// return charsequence
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string:");
		String s = sc.nextLine();

		System.out.println();

//		String[] arrStr = s.split("-", 2);
//		String[] arrStr = s.split("\\s", 2);
//
//		for (String str : arrStr) {
//			System.out.println(str);
//		}
	}

}
