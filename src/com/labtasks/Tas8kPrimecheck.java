package com.labtasks;

import java.util.Scanner;

public class Tas8kPrimecheck {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the 1st prime number:");
		int a = sc.nextInt();

		System.out.println("Enter the 2nd prime number:");
		int b = sc.nextInt();
		int sum = 0;
		for (int i = 1; i < a; i++) {
			int count = 0;
			if (a % i == 0 || b % i == 0) {
				count++;
			}
			if (count == 2) {
				System.out.println(count);
			}

		}

	}

}
