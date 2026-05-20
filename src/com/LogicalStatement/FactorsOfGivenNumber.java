package com.LogicalStatement;

import java.util.Scanner;

//WAP to find factors of a given numbers
public class FactorsOfGivenNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int a = sc.nextInt();
		for (int i = 1; i <= a / 2; i++) {
			if (a % i == 0) {
				System.out.println("the given number factors are:" + " " + i);
			}
		}
	}

}
