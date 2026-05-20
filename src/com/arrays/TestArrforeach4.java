package com.arrays;

import java.util.Scanner;

public class TestArrforeach4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the Size:");
		int size = sc.nextInt();

		int[] n = new int[size];
		int[] rev = new int[size];

		System.out.println("Enter the Elements in the Array:");

		for (int i = 0; i < size; i++) {
			n[i] = sc.nextInt();
		}

		// Reversing the array
		for (int i = 0; i < size; i++) {
			rev[i] = n[size - 1 - i];
		}

		System.out.println("Reversed Array using for-each:");

		for (int num : rev) {
			System.out.println(num);
		}
	}

}
