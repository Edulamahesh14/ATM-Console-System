package com.stringhandling;

import java.util.Scanner;

public class TestStrDemo10 {

	public static void main(String[] args) {

		String s1 = "All the best";
		System.out.println(s1.toUpperCase());

		String s2 = "GOOD LUCK";
		System.out.println(s2.toLowerCase());

		Scanner sc = new Scanner(System.in);
		System.out.println("please enter the string:");
		String a = sc.nextLine();

		System.out.println("enter the string to search:");
		String b = sc.nextLine();

		if (a.toLowerCase().contains(b)) {
			System.out.println("Given string is present!!");
		} else {
			System.out.println("Given string is not present!!");
		}

	}

}
