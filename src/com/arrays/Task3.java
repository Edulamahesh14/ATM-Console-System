package com.arrays;

import java.util.Scanner;

public class Task3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size of the Array:");
		int a = sc.nextInt();

		int[] n = new int[a];
		System.out.println("Enter the elements in the array:");
		for (int i = 0; i < n.length; i++) {
			n[i] = sc.nextInt();
		}

		int max = n[0];

		for (int i = 1; i < n.length; i++) {
			if (n[i] > max) {
				max = n[i];
			}
		}

		System.out.println("largest element in the array:" + max);

	}

}
