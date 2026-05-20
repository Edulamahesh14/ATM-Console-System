package com.arrays;

import java.util.Scanner;

public class Task6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size of the array:");
		int a = sc.nextInt();

		int[] n = new int[a];
		System.out.println("Enter the elements of the array:");
		for (int i = 0; i < n.length; i++) {
			n[i] = sc.nextInt();
		}
		System.out.print("elements of the array:");
		for (int i = 0; i < n.length; i++) {
			System.out.print(n[i] + " ");
		}
		int start = 0;
		int end = n.length - 1;
		while (start < end) {
			int temp = n[start];
			n[start] = n[end];
			n[end] = temp;
			start++;
			end--;
		}
		System.out.println();
		System.out.print("Reversing an given array:");
		for (int i = 0; i < n.length; i++) {
			System.out.print(n[i] + " ");
		}
	}
}
