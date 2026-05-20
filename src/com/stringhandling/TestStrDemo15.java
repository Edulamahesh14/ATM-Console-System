package com.stringhandling;

import java.util.Scanner;

public class TestStrDemo15 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string:");
		String s = sc.nextLine();
		System.out.println("The Given String:" + s);

		System.out.println("Enter a String which you want to update:");
		String s1 = sc.next();
		System.out.println("Enter updated String:");
		String s2 = sc.next();
		s = s.replace(s1, s2);
		System.out.println("Updated String:" + s);
	}

}
