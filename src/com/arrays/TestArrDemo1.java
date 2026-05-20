package com.arrays;

public class TestArrDemo1 {

	public static void main(String[] args) {
		// Declaring
		int[] ages;

		// Creating
		ages = new int[5];

		// Initialization
		ages[0] = 21;
		ages[1] = 24;
		ages[2] = 23;
		ages[3] = 38;
		ages[4] = 34;

		for (int age : ages) {
			System.out.println(age);
		}

	}

}
