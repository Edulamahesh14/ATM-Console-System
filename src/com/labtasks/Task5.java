package com.labtasks;

//Given a digit d (0 to 9), find the sum of the first 50 positive integers (integers > 0) 
//that end with digit d.

import java.util.Scanner;

public class Task5 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int d = sc.nextInt();
		System.out.println(whileLoop(d));
	}

	public static int whileLoop(int d) {
		int count = 0;
		int num = d;
		int sum = 0;
		while (count < 50) {
			if (num > 0) {
				sum = sum + num;
				count++;
			}
			num = num + 10;
		}
		return sum;
	}
}
