package com.arrays;

public class Task8 {

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 2, 4, 1 };

//		System.out.println("Duplicate Numbers:");
//		for (int i = 0; i < a.length; i++) {
//			for (int j = i + 1; j < a.length; j++) {
//				if (a[i] == a[j]) {
//					System.out.print(a[i] + " ");
//				}
//			}
		System.out.println("Duplicate elements:");

		for (int i = 0; i < a.length; i++) {

			boolean isDuplicate = false;

			for (int j = i + 1; j < a.length; j++) {
				if (a[i] == a[j]) {
					isDuplicate = true;
					break;
				}
			}

			boolean alreadyPrinted = false;

			for (int k = 0; k < i; k++) {
				if (a[k] == a[i]) {
					alreadyPrinted = true;
					break;
				}
			}

			if (isDuplicate && !alreadyPrinted) {
				System.out.print(a[i] + " ");
			}
		}

	}

}
