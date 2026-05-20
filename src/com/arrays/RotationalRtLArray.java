package com.arrays;

import java.util.Scanner;

public class RotationalRtLArray {

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 5, 6, 7, 8 };
		int n1 = a.length;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the the number how many times rotation from right to left:");
		int k = sc.nextInt();
		reverseArray(a, 0, n1 - 1);
		rotationRtL(a, k);

		for (int a1 : a) {
			System.out.print(a1 + " ");
		}
	}

	public static void rotationRtL(int[] a, int k) {
		int n1 = a.length;
		reverseArray(a, 0, k - 1);
		reverseArray(a, k, n1 - 1);

	}

	public static void reverseArray(int[] a, int start, int end) {
		int temp = 0;

		while (start <= end) {
			temp = a[start];
			a[start] = a[end];
			a[end] = temp;
			start++;
			end--;
		}
	}

}
