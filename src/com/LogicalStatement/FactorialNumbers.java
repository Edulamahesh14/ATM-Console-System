package com.LogicalStatement;

import java.util.Scanner;

public class FactorialNumbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int a = sc.nextInt();
		int fact = 1;

		while (a != 0) {
			fact = a * fact;
			a--;
		}
		System.out.println("Factorial of a given number is " + fact);
	}

}
