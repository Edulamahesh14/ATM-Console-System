package com.stringhandling;

import java.util.Scanner;

public class TestStrDemo12 {

	public static void main(String[] args) {

		TestStrDemo12 t = new TestStrDemo12();
		System.out.println(t.hashCode());

		String s = "Srikanth";
		System.out.println(s.hashCode());

		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter username:");
		String username = sc.next();
		sc.nextLine();
		System.out.println("Please enter password");
		String password = sc.nextLine();

		if (username.equalsIgnoreCase("Admin") && password.equals("admin@12345")) {
			System.out.println("Welcome Admin");
		} else {
			System.err.println("Invalid credidentials");
		}
	}

}
