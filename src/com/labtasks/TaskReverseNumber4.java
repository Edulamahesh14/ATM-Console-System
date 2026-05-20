package com.labtasks;

import java.util.Scanner;

public class TaskReverseNumber4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = sc.nextInt();
		System.out.println("Reversing a number:" + reverse(n));
	}

	public static int reverse(int n) {
		int rev = 0;
		int rem = 0;
		int sign = (n < 0) ? -1 : 1;// just make the number negative after the loop
		n = Math.abs(n);// if number is negative it will change to positive due to loops

		while (n > 0) {
			rem = n % 10;
			rev = (rev * 10) + rem;
			n = n / 10;
		}
		return rev * sign;
	}

}
