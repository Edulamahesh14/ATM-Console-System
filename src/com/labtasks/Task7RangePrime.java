package com.labtasks;

import java.util.Scanner;

public class Task7RangePrime {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter starting range:");
		int a = sc.nextInt();

		System.out.println("Enter Ending range:");
		int b = sc.nextInt();
		int sum = 0;

		for (int i = a; i <= b; i++) {
			int count = 0;
			for (int j = 1; j <= i; j++) {
				if (i % j == 0) {
					count++;
				}
			}
			if (count == 2) {
				System.out.println(i);
				sum = sum + i;
			}

		}
		System.out.println(sum);

	}
}
