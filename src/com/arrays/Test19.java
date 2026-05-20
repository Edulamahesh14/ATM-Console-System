package com.arrays;

public class Test19 {

	public static void main(String[] args) {
		int[] a = { 11, 15, 2, 7 };
		int target = 10;
		boolean found = false;

		for (int i = 0; i < a.length; i++) {
			for (int j = i + 1; j < a.length; j++) {
				if (a[i] + a[j] == target) {
					System.out.println(a[i] + " " + a[j]);
					found = true;
					return;
				}
			}
		}
		if (!found) {
			System.out.println("No Target Available");
		}

	}

}
