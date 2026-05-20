package com.arrays;

public class Task5 {
//second largest number in the array
	public static void main(String[] args) {
		int[] a = { 10, 15, 20, 30, 25, 50 };

		int largest = a[0];
		int secondlargest = Integer.MIN_VALUE;

		for (int i = 1; i < a.length; i++) {
			if (a[i] > largest) {
				secondlargest = largest;
				largest = a[i];

			} else if (a[i] > secondlargest && a[i] != largest) {
				secondlargest = a[i];
			}
		}
		System.out.println("Second Largest value:" + secondlargest);
	}
}
