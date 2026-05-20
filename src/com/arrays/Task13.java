package com.arrays;

public class Task13 {

	public static void main(String[] args) {
		int[] a = { 10, 3, 25, 7, 2, 76 };

		int max = a[0];
		int min = a[0];

//		for (int i = 0; i < a.length; i++) {
//			for (int j = i + 1; j < a.length; j++) {
//				if (a[j] > max) {
//					max = a[j];
//				} else if (a[j] < min) {
//					min = a[j];
//				}
//			}
//		}
//		System.out.println("Maximum Number:" + max);
//		System.out.println("Minimum Number:" + min);

		for (int i = 0; i < a.length; i++) {
			if (a[i] > max) {
				max = a[i];
			}
			if (a[i] < min) {
				min = a[i];
			}
		}
		System.out.println("Maximum value:" + max);
		System.out.println("Minimum value:" + min);

	}

}
