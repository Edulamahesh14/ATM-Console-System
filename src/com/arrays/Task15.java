package com.arrays;

public class Task15 {

	public static void main(String[] args) {
		int[] a = { 10, 6, 3, 2, 20, 10, 6, 3 };

		for (int i = 0; i < a.length; i++) {

			// Step 1: check if already counted
			boolean alreadyExist = false;
			int count = 0;
			for (int j = 0; j < i; j++) {
				if (a[i] == a[j]) {
					count++;
					alreadyExist = true;
					break;
				}
			}

			if (alreadyExist) {
				System.out.print(a[i] + " ");
			}

			// Step 3: print result
			System.out.println(a[i] + " → " + count + " times");
		}

	}

}
