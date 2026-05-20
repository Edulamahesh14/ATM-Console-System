package com.LogicalStatement;

import java.util.Scanner;

public class DeciToBinary {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Decimal number:");
		int a = sc.nextInt();
		int r = 0;
		int i = 0;
		int[] arr = new int[100];
		while (a > 0) {
			r = a % 2;
			a = a / 2;
			arr[i] = r;
			i++;

		}
		for (int j = i - 1; j >= 0; j--) {
			System.out.print(arr[j] + " ");
		}

	}

}
