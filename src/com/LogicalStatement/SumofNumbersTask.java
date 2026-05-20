package com.LogicalStatement;

import java.util.Scanner;

public class SumofNumbersTask {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String yn = "";
		do {
			System.out.println("Enter the  Number:");
			int a = sc.nextInt();
			int r = 0;
			int sum = 0;

			while (a != 0) {
				r = a % 10; // remainder
				a = a / 10; // quotient
				sum = sum + r;
			}
			System.out.println("Sum of the numbers:" + sum);
			System.out.println("Do you  want to continue Y or N:");
			yn = sc.next();
		} while (yn.equalsIgnoreCase("Y"));

	}

}
