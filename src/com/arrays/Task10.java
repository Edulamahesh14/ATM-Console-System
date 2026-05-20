package com.arrays;

public class Task10 {

	public static void main(String[] args) {
		int[] a = { 10, 6, 3, 2, 20, 10, 6, 3 };
		int count = 0;

		for (int i = 0; i < a.length; i++) {
			boolean alreadyExists = false;

			for (int j = 0; j < i; j++) {
				if (a[i] == a[j]) {
					alreadyExists = true;
					break;
				}
			}
			if (alreadyExists) {
				count++;
				System.out.print(a[i] + " ");
			}

		}
		System.out.println();
		System.out.print("Count of the Unique values:" + count);

	}

}
