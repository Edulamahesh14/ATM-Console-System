package com.arrays;

//selection sort
public class SelectionSortTechnique {

	public static void main(String[] args) {
		int[] a = { 50, 40, 30, 10, 20, 5 };
		int temp = 0;

		for (int i = 0; i < a.length; i++) {
			int min = i;
			for (int j = i + 1; j < a.length; j++) {
				if (a[j] < a[min]) {
					min = j;
				}
			}
			temp = a[i];
			a[i] = a[min];
			a[min] = temp;
		}

		for (int element : a) {
			System.out.println(element);
		}
	}
}
