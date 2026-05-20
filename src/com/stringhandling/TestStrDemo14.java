package com.stringhandling;

import java.util.Scanner;

public class TestStrDemo14 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string:");
		String s = sc.nextLine();
		System.out.println("The Given String:" + s);

		System.out.println("Enter a character which you want to update:");
		char c = sc.next().charAt(0);
		System.out.println("Enter updated character:");
		char c1 = sc.next().charAt(0);
		s = s.replace(c, c1);
		System.out.println("Updated String:" + s);
	}

}
