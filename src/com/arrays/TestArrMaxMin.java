package com.arrays;

public class TestArrMaxMin {

	public static void main(String[] args) {
		int[] n = { 8, 4, 5 };

		int min = n[0];
		int max = n[0];

		// i=0
		// 8<8-->false--> 8>8 -->false

		// i=1
		// 4<8-->true --> min=4 4>8 --->false

		// i=2
		// 5<4--->false --->5>8 ---->false max=8

		// representation
		for (int i = 0; i <= n.length; i++) {
			if (n[i] < min) {
				min = n[i];
			} else if (n[i] > max) {
				max = n[i];
			}
		}
		System.out.println("Minimum value in the array:" + min);
		System.out.println("Maximum value in the array:" + max);

	}

}
