package com.arrays;

public class TestArrforeach {

	public static void main(String[] args) {
		int[] numbers = new int[5];

		numbers[0] = 72;
		numbers[1] = 12;
		numbers[2] = 23;
		numbers[3] = 42;
		numbers[4] = 22;

		// using for-each-loop
		for (int number : numbers) {
			System.out.println(number);
		}

	}

}
