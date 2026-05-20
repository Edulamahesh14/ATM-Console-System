package com.arrays;

public class BubbleSortTechnique {

	public static void main(String[] args) {

		int[] a = { 5, 10, 40, 20, 30, 70, 50, 2 };
		int temp = 0;

		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a.length - 1 - i; j++) {
				if (a[j] > a[j + 1]) {
					temp = a[j + 1];
					a[j + 1] = a[j];
					a[j] = temp;
				}
			}
		}
		// represent
		for (int element : a) {
			System.out.print(element + " ");
		}
		System.out.println();
		System.out.println("Min value in the array:" + a[0]);
		System.out.println("Max value in the array:" + a[a.length - 1]);
		System.out.println("value in the array:" + a[a.length - 2]);

	}

}
