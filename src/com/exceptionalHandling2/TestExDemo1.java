package com.exceptionalHandling2;

import java.util.Scanner;

public class TestExDemo1 {

	static void hello() {
		System.out.println("Hello sandeep!!");
	}

	public static void main(String[] args) {
		System.out.println("Main method started!!");
		Scanner sc = new Scanner(System.in);

		System.out.println("Please enter a number:");
		int a = sc.nextInt();

		System.out.println("Please enter b number:");
		int b = sc.nextInt();

		try {
			System.out.println(a / b);
			System.out.println("in try");
		} catch (ArithmeticException e) {
			System.out.println("in catch");
			e.printStackTrace();
		}

		hello();
		System.out.println("Exceptonal handling is very simple!!");
		System.out.println("main method started!!");
	}

}
