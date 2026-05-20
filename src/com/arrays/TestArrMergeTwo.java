package com.arrays;

public class TestArrMergeTwo {

	public static void main(String[] args) {
		int[] a = { 0, 2, 1 };
		int aLen = a.length;

		int[] b = { 1, 3, 4, 5, 6 };
		int bLen = b.length;

		int[] c = new int[aLen + bLen];

		for (int i = 0; i < a.length; i++) {
			c[i] = a[i];
		}
		for (int i = 0; i < b.length; i++) {
			c[aLen + i] = b[i];
		}
		for (int element : c) {
			System.out.print(element + " ");
		}

	}

}
