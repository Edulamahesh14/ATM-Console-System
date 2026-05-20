package com.arrays;

import java.util.Scanner;

public class FindprimeNumbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the  Size of the array");
		int a = sc.nextInt();
		System.out.println("Enter the elements of the array");
		int[] n = new int[a];
		for (int i = 0; i < a; i++) {
			n[i] = sc.nextInt();
		}

		for (int i = 0; i < a; i++) {
			boolean flag = true;
			if (n[i] == 1) {
				flag = false;
			}
			for (int j = 2; j < n[i]; j++) {
				if (n[i] % j == 0) {
					flag = false;
					break;
				}
			}

			if (flag) {
				System.out.println(n[i]);
			}
		}
	}

}
