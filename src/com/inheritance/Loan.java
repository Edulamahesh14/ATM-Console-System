package com.inheritance;

import java.util.Scanner;

public class Loan {

	static Scanner sc = new Scanner(System.in);

	String getAddressInfo() {
		String address = "";
		System.out.println("Enter your flat no:");
		String flatno = sc.next();

		System.out.println("Enter your street no:");
		String street = sc.next();

		System.out.println("Enter your city name:");
		String city = sc.next();

		System.out.println("Enter your state name:");
		String state = sc.next();

		System.out.println("Enter your pin no:");
		long pin = sc.nextLong();

		address = "Flat no:" + flatno + " " + "Street:" + street + " " + "City:" + city + " " + "state:" + state + " "
				+ "Pincode:" + pin + " ";
		return address;
	}

	double getROI() {
		double roi = 10.5;
		return roi;
	}

	double getSalinfo() {
		System.out.println("Enter your salary:");
		double sal = sc.nextDouble();
		return sal;
	}

	int getcibilscore() {
		System.out.println("Enter your cibilscore:");
		int cibil = sc.nextInt();
		return cibil;
	}

}
