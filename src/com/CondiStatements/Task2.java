package com.CondiStatements;

import java.util.Scanner;

public class Task2 {
//Write a Java program to find the sum of numbers from 1 to 10 using a for loop 
//Take the input value from the user using Scanner.  

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number:");
		int a = sc.nextInt();
		int sum = 0;
		for (int i = 1; i <= a; i++) {
			sum = sum + i;
		}
		System.out.println(sum);
	}

}
