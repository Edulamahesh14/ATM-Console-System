package com.inheritance;

//this is child
public class HomeLoan extends Loan {

	public static void main(String[] args) {
		System.out.println("Welcome to Vcube Banking for Home Loan!!");

		HomeLoan p = new HomeLoan();
		double salary = p.getSalinfo();
		int cibilscore = p.getcibilscore();

		if (salary > 500000 && cibilscore >= 700) {
			System.out.println("Congragulations,your loan got approved!!");
			System.out.println("Your loan rate of intrest is:" + p.getROI());
			System.out.println("Please enter your address details:");
			System.out.println(p.getAddressInfo());
			p.getHomeLoanDocumentsinfo();
		} else {
			System.out.println("Sorry!!");
		}
	}

	void getHomeLoanDocumentsinfo() {
		System.out.println("All home loan documents have been verified!!");
	}

}
