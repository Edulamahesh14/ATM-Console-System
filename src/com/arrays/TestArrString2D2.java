package com.arrays;

public class TestArrString2D2 {

	public static void main(String[] args) {
		int[][] n = new int[2][];// 0 1
		n[0] = new int[3];// 0 1 2
		n[1] = new int[2];// 0 1

		n[0][0] = 10;
		n[0][1] = 20;
		n[0][2] = 30;

		n[1][0] = 50;
		n[1][1] = 60;

		for (int[] element : n) {
			for (int j = 0; j < element.length; j++) {
				System.out.print(element[j] + " ");
			}
			System.out.println();
		}

	}

}
