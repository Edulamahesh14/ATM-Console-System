package com.LogicalStatement;

import java.util.Scanner;

public class FactorsReusableMethod {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int a = sc.nextInt();

		findFactors(a);
	}

	public static void findFactors(int a) {
		for (int i = 1; i <= a / 2; i++) {
			if (a % i == 0) {
				System.out.println(i + " ");
			}
		}
		System.out.println(a);

	}

}
