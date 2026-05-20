package com.LogicalStatement;

import java.util.Scanner;

public class SwitchTask2 {
	public static void main(String[] args) {
		System.out.println("Welcome to Shopping cart");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter shirt size Number:");
		int shirtSize = sc.nextInt();

		switch (shirtSize) {
		case 36 -> System.out.println("small");
		case 38 -> System.out.println("Medium");
		case 40 -> System.out.println("Large");
		case 42 -> System.out.println("XL");
		case 44 -> System.out.println("XXL");
		default -> System.out.println("Invalid Size Details:");
		}
	}

}
