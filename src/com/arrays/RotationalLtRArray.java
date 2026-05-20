package com.arrays;

import java.util.Scanner;

public class RotationalLtRArray {

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 5, 6, 7 };
		int n1 = a.length;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Rotational number left to right");
		int k = sc.nextInt();

		rotationalLtR(a, k);

		for (int a1 : a) {
			System.out.print(a1 + " ");
		}
	}

	public static void rotationalLtR(int[] a, int k) {
		int n1 = a.length;
		reverseArray(a, 0, k - 1);
		reverseArray(a, k, n1 - 1);
		reverseArray(a, 0, n1 - 1);
	}

	public static void reverseArray(int[] a, int start, int end) {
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
