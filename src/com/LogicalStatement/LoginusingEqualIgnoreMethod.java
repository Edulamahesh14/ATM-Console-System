package com.LogicalStatement;

import java.util.Scanner;

public class LoginusingEqualIgnoreMethod {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a UserName:");
		String username = sc.next();

		System.out.println("Enter a Password:");
		String password = sc.next();

		if (username.equalsIgnoreCase("Admin") && password.equals("mahesh123")) {

			System.out.println("Welcome to Admin");
		} else {
			System.out.println("Invalid Username or Password");
		}

		sc.close();
	}
}
