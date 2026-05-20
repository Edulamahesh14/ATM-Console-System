package com.LogicalStatement;

import java.util.Scanner;

public class Matrimonytask2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Welcome to Vcube Matrimony");

		System.out.println("what is your name:");
		String a = sc.nextLine();

		System.out.println("What is the Package:");
		double sal = sc.nextDouble();

		if (sal >= 2500000) {
			System.out.println("Okay Proceed");

			System.out.println("Can you Enter the age");
			int age = sc.nextInt();

			if (age <= 28) {
				System.out.println("Okay add more");
				System.out.println("Can you add your Height & Weight!");
				float height = sc.nextFloat();
				if (height >= 5.6 && height <= 6.2) {
					System.out.println("Great height");
					System.out.println("can you tell me your weight:");
					float weight = sc.nextFloat();
					if (weight <= 65) {
						System.out.println("Thanks we will Think of it !");
						System.out.println("Do you have siblings?");
						boolean status = sc.nextBoolean();
						if (!status) {
							System.out.println("Thanks for Providing all details, will connect tommorow");
						} else {
							System.out.println("we will get back to you soon!!");
						}
					} else {
						System.out.println("you must need to join GYM");
					}
				} else {
					System.out.println("Your too short");
				}
			} else {
				System.out.println("your too old");
			}

		} else {
			System.out.println("Sorry");
			System.out.println("may i know your property details");
			double prop = sc.nextDouble();
			if (prop > 500000000) {
				System.out.println("Congratulations, will connect tommorow");
			} else {
				System.out.println("Sorry");
			}
		}

	}

}
