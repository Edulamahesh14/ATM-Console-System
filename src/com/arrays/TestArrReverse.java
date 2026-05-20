package com.arrays;

import java.util.Scanner;

public class TestArrReverse {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Size:");
		int size = sc.nextInt();
		int[] n = new int[size];

		System.out.println("Enter the Array Numbers:");
		for (int i = 0; i < size; i++) {
			n[i] = sc.nextInt();
		}

		// represent
		System.out.println("Representing an array:");
		for (int i = 0; i < size; i++) {
			System.out.println(n[i]);

		}

		// reversing
		System.out.println("Reversing an array:");
		for (int i = size - 1; i >= 0; i--) {
			System.out.println(n[i]);

		}

	}

}
