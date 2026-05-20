package com.LogicalStatement;

import java.util.Scanner;

public class PerfectNumberBooleanType {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int sum = 0;
		boolean status = toCheckPerfect(a);

		if (status) {
			System.out.println("The Given number is a Perfect Number");
		} else {
			System.out.println("the Given number is not a perfect number");
		}

	}

	static boolean toCheckPerfect(int a) {
		int sum = 0;// 1+2+3->6

		boolean status = false;
		for (int i = 0; i <= a / 2; i++) {
			if (a % i == 0) {
				sum = sum + i;
			}
			if (sum == a) {
				status = true;
			}
		}
		return status;
	}

}
