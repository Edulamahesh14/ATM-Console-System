package com.stringhandling;

import java.util.Scanner;

//WAP to find a reverse string of a given string..?
//WAP to check Palindrome or not..?
public class TestStrDemo6 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String:");
		String a = sc.nextLine();

		String rstr = "";
		for (int i = 0; i < a.length(); i++) {
			char b = a.charAt(i);
			rstr = b + rstr;
		}
		System.out.println();
		System.out.println("Reversing the string:" + rstr);

//		String s = "Vcube software solution";
//		System.out.println(s.charAt(5));//space also calculated
//		System.out.println(s.charAt(6));
	}

}
