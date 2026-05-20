package com.LogicalStatement;

import java.util.Scanner;

public class FactorialWithMethod {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int a = sc.nextInt();

		FactorialofNumber(a);
	}

	public static void FactorialofNumber(int a) {
		int fact = 1;
		while (a != 0) {
			fact = fact * a;
			a--;
		}
		System.out.println("Given number factorial is:" + fact);
	}
}
