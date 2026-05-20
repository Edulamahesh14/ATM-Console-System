package com.LogicalStatement;

import java.util.Scanner;

public class JerseySwitch {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Jersey No:");
		int JerseyNo = sc.nextInt();

		switch (JerseyNo) {
		case 7:
			System.out.println("Mahindra Sigh Dhoni");
			break;

		case 45:
			System.out.println("Rohith Sharma");
			break;

		case 18:
			System.out.println("Virat Kohli" );
			break;
		case 33:
			System.out.println("Hardik Pandia");
			break;
		case 1:
			System.out.println("KL Rahul");
			break;

		default:
			System.out.println("Invalid Jersey Number");
			break;
		}
	}
}
