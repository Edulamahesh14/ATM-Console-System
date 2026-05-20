package com.exceptionalHandling2;

import java.util.Scanner;

public class TestexDemo15 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a number:");
		int a = sc.nextInt();

		System.out.println("Enter b number:");
		int b = sc.nextInt();

		if (b == 0) {
			System.out.println("in if");
			throw new ArithmeticException("zero is not valid!!");
		} else {
			System.out.println(a / b);
		}
		System.out.println("main method ended!");
	}
}
