package com.arrays;

public class TestArrDemo4 {

	public static void main(String[] args) {
//		int[] n = new int[0]; first way of intializing an array
//		System.out.println(n);

		int[] n = {};// second way of the intializing an array
		System.out.println(n);// [I@4517d9a3

		int sum = 0;
		int avg = 0;

		int[] n1 = { 23, 34, 23, 45, 24, 39 };
		System.out.println(n1);// [I@372f7a8d

		for (int element : n1) {
			System.out.print(element + " ");
			sum = sum + element;
		}
		System.out.println();
		System.out.println("Sum of the given numbers:" + sum);
		avg = sum / n1.length;
		System.out.println("Average of the given numbers:" + avg);

	}

}
