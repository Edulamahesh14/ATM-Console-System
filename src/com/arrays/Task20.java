package com.arrays;

public class Task20 {

	public static void main(String[] args) {
		int[] a = { 1, 5, 7, -1, 5 };
		int count = 0;
		int target = 6;
		for (int i = 0; i < a.length; i++) {
			for (int j = i + 1; j < a.length; j++) {
				if (a[i] + a[j] == target) {
					count++;
					System.out.println(a[i] + " + " + a[j] + " = " + target);
				}
			}
		}
		System.out.println("count=" + count);
	}

}
