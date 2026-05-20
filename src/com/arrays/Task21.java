package com.arrays;

public class Task21 {

	public static void main(String[] args) {
		int[] a = { 0, 1, 0, 3, 12 };
		int index = 0;// non-zero values i want to store here in index a[0],a[1]

		for (int i = 0; i < a.length; i++) {
			if (a[i] != 0) {
				a[index] = a[i];
				index++;
			}
		}
		while (index < a.length) {
			a[index] = 0;
			index++;
		}

		for (int i = 0; i < a.length; i++) {
			System.out.println(a[i]);
		}
	}

}
