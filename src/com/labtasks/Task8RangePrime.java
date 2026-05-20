package com.labtasks;

import java.util.Scanner;

public class Task8RangePrime {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the first range of the number:");
		int a = sc.nextInt();

		System.out.println("Enter the second range of the number:");
		int b = sc.nextInt();
		int sum = 0;
		int valueCount = 0;
		for (int i = a; i <= b; i++) {
			int count = 0;
			for (int j = 1; j <= i; j++) {
				if (i % j == 0) {
					count++;
				}
			}
// this is the basic level
//			if (count == 2) {
//				valueCount++;
//				if (valueCount <= 5) {
//					sum = sum + i;
//					System.out.print(i + ",");
//				}
//			}
//
			if (count == 2 && valueCount < 5) {
				System.out.print(i + ",");
				sum = sum + i;
				valueCount++; // Without valueCount++, it will never know how many primes were already taken.
				// One more prime number is found”
			}

		}
		System.out.println();
		System.out.println("Sum of the prime numbers from range " + a + " and " + b + " is:" + sum);
		if (sum % 2 == 0) {
			System.out.println("the given number is even ");
		} else {
			System.out.println("the given number is odd ");
		}

	}

}
