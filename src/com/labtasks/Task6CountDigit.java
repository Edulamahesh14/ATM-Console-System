package com.labtasks;

import java.util.Scanner;

public class Task6CountDigit {

	public static int countDigit(int n) {
		if (n == 0) {
			return 1;
		}

		int countDigit = 0;
		while (n > 0) {
			n = n / 10;
			countDigit++;
		}
		return countDigit;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = sc.nextInt();
		System.out.println(countDigit(n));
	}
}
