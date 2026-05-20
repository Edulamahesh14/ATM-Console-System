package com.arrays;

import java.util.Scanner;

public class Task4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size of the Array:");
		int a = sc.nextInt();

		int[] n = new int[a];
		System.out.println("Enter the elements in the array:");
		for (int i = 0; i < n.length; i++) {
			n[i] = sc.nextInt();
		}
		int sum = 0;

		for (int element : n) {
//			sum += n[i];
			sum = sum + element;
		}
		System.out.println("Sum of the array:" + sum);

	}

}
