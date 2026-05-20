package com.arrays;

import java.util.Scanner;

public class Task22 {

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 5 };
		int n1 = a.length;

		Scanner sc = new Scanner(System.in);
		System.out.println("Right roation times we need:");
		int k = sc.nextInt();

		rotationRtL(a, k);

		for (int a1 : a) {
			System.out.print(a1 + " ");
		}
	}

	public static void rotationRtL(int[] a, int k) {
		int n = a.length;
		k = k % n;

		arrayreverse(a, 0, n - 1);
		arrayreverse(a, 0, k - 1);
		arrayreverse(a, k, n - 1);

	}

	public static void arrayreverse(int[] a, int start, int end) {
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
