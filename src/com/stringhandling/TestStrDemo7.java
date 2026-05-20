package com.stringhandling;

import java.util.Scanner;

//WAP given string is Palindrome or not..?
public class TestStrDemo7 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string:");
		String a = sc.nextLine();
		String rstr = "";
		for (int i = 0; i < a.length(); i++) {
			char b = a.charAt(i);
			rstr = b + rstr;
		}
		if (a.equals(rstr)) {
			System.out.println(a + " is Palindrome");
		} else {
			System.out.println(a + " is not a Palindrome");
		}

	}

}
