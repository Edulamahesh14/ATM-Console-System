package com.arrays;

public class TestArrSecond {

	public static void main(String[] args) {

		int[][] n = new int[2][2];// 0 1 //0 1 2*2
		System.out.println(n.length);// array.length number of the rows
		System.out.println(n[1].length);// array[row].length is number of columns
		// 00 01
		// 10 11

		n[0][0] = 101;
		n[0][1] = 102;
		n[1][0] = 103;
		n[1][1] = 104;
		// i=0
		// 0<2-->true
		// j=0
		// 0<2 -->true
		// [0][0]-->101
		// j=1
		// 1<2-->true
		// [0][1]-->102
		// j=2
		// 2<2-->false
		// i=1
		// 1<2-->true
		// j=0
		// 0<2 -->true
		// [1][0]-->103
		// j=1
		// 1<2-->true
		// [1][1]-->104
		// j=2
		// 2<2-->false
		// i=2
		// 2<2-->false loop stoped
		for (int[] element : n) {
			for (int j = 0; j < element.length; j++) {
				System.out.print(element[j] + " ");
			}
			System.out.println();
		}

	}

}
