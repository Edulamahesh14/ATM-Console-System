package com.arrays;

import java.util.Scanner;

public class Test21 {

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 5 };
		int n = a.length;

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter rotation times you needed from left to right:");
		int k = sc.nextInt();

		rotationLtR(a, k);

		for (int a1 : a) {
			System.out.print(a1 + " ");
		}

	}

	public static void rotationLtR(int[] a, int k) {
		int n = a.length;
		reversearray(a, 0, k - 1);
		reversearray(a, k, n - 1);
		reversearray(a, 0, n - 1);

	}

	public static void reversearray(int[] a, int start, int end) {
		int temp = 0;

		while (start < end) {
			temp = a[start];
			a[start] = a[end];
			a[end] = temp;

			start++;
			end--;
		}

	}

}
