package com.arrays;

import java.util.Scanner;

public class TestArrforeach3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the numbers:");
		int sizes = sc.nextInt();
		int[] n = new int[sizes];

		System.out.println("Enter the elements in the array:");
		for (int i = 0; i < sizes; i++) {
			n[i] = sc.nextInt();
		}

		for (int num : n) {
			System.out.println(num);
		}

	}

}
