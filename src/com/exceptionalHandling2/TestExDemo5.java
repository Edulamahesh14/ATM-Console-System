package com.exceptionalHandling2;

public class TestExDemo5 {

	public static void main(String[] args) {
		System.out.println("Main method started!!");
		int[] numbers = new int[4];

		try {
			numbers[0] = 21;
			numbers[1] = 22;
			numbers[2] = 23;
			numbers[3] = 24;
			numbers[4] = 25;
			System.out.println("in try");
		} catch (ArrayIndexOutOfBoundsException e) {
			System.err.println("in catch");
			e.printStackTrace();
		}

		System.out.println("for loop started");
		for (int i = 0; i < numbers.length; i++) {
			System.out.println(numbers[i]);
		}

		System.out.println("Main method ended!!");

	}
}
