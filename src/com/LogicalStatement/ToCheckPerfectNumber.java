package com.LogicalStatement;

import java.util.Scanner;

public class ToCheckPerfectNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int a = sc.nextInt();
		int sum = 0;
		for (int i = 1; i <= a / 2; i++) {
			if (a % i == 0) {
				sum = sum + i;
			}
		}
		if (sum == a) {
			System.out.println("the given numbr is perfect ");
		} else {
			System.out.println("the given numbr is not a perfect ");

		}

	}

}
