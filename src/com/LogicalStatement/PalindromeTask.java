package com.LogicalStatement;

import java.util.Scanner;

public class PalindromeTask {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int a = sc.nextInt();
		int temp = a;
		int rem = 0;
		int rev = 0;
		while (a != 0) {
			rem = a % 10;// get last digit
			rev = rev * 10 + rem;// add value of digit to here
			a = a / 10;// remove the last digit
		}

		if (temp == rev) {
			System.out.println("Given number is a Palindrome");
		} else {
			System.out.println("Given number is not a Palindrome");
		}

	}

}
