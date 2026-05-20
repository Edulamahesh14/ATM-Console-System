package com.arrays;

import java.util.Scanner;

public class TestArrConsolecheck {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size of the Array:");
		int size = sc.nextInt();// 5
		int[] n = new int[size];// 0 1 2 3 4

		System.out.println("Enter the numbers of the Array:" + size);
		for (int i = 0; i < size; i++) {
			n[i] = sc.nextInt();
		}

		// representing an array
		System.out.println("Representing the Number");
		for (int i = 0; i < size; i++) {
			if (n[i] % 2 == 0) {
				System.out.println("The given input even number values are:" + n[i]);
			}
		}

	}

}
