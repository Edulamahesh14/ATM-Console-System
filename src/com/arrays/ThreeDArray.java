package com.arrays;

public class ThreeDArray {

	public static void main(String[] args) {
		int[][][] arr = new int[3][3][3];// 012 012 012

		for (int[][] arr2 : arr) {
			for (int[] arr1 : arr2) {
				for (int e : arr1) {
					System.out.print(e + " ");
				}
				System.out.println();
			}
			System.out.println();
		}
	}

}
