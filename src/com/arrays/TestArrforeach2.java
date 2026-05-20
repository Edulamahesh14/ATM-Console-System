package com.arrays;

public class TestArrforeach2 {

	public static void main(String[] args) {
		int[] numbers = { 22, 34, 1, 4, 5 };
		int min = numbers[0];
		int max = numbers[0];

//		for (int i = 0; i < numbers.length; i++) {
//			if (numbers[i] < min) {
//				min = numbers[i];
//			}
//			if (numbers[i] > max) {
//				max = numbers[i];
//			}
//			System.out.println(numbers[i]);
//		}

		for (int number : numbers) {
			if (number < min) {
				min = number;
			} else if (number > max) {
				max = number;
			}

		}

		System.out.println("maximum value:" + max);
		System.out.println("minimum value:" + min);
	}

}
