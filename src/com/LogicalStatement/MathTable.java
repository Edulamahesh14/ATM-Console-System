package com.LogicalStatement;

import java.util.Scanner;

//WAP to print math tables
public class MathTable {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Table Name");
		int a = sc.nextInt();
		System.out.println("Enter the number of tables:");
		int b = sc.nextInt();
		for (int i = 1; i <= b; i++) {
			System.out.println(a + "*" + i + "=" + a * i);
		}
	}

}
