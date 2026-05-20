package com.arrays;

import java.util.Scanner;

public class TestArrDemo6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Size:");
		int size = sc.nextInt();

		String[] n = new String[size];
		System.out.println("Enter the Array String elements:");

		// represent
		for (int i = 0; i < size; i++) {
			n[i] = sc.next();
		}

		for (int i = 0; i < size; i++) {
			System.out.println(n[i]);
		}

	}

}
