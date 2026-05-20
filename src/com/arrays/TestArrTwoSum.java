package com.arrays;

public class TestArrTwoSum {

	public static void main(String[] args) {
		int[] num = { 1, 2, 3, 4, 5 };
		int[] num1 = { 1, 2, 3, 4, 5, 6, 7, 8 };
		int[] num2 = new int[num.length];

		for (int i = 0; i < num.length; i++) {
			num2[i] = num[i] + num1[i];
			System.out.println(num2[i]);
		}
	}

}
