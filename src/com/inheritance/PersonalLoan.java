package com.inheritance;

//this is child
public class PersonalLoan extends Loan {

	public static void main(String[] args) {
		System.out.println("Welcome to Vcube Banking for Personal Loan!!");

		PersonalLoan p = new PersonalLoan();
		double salary = p.getSalinfo();
		int cibilscore = p.getcibilscore();

		if (salary > 700000 && cibilscore >= 750) {
			System.out.println("Congragulations,your loan got approved!!");
			System.out.println("Your loan rate of intrest is:" + p.getROI());
			System.out.println("Please enter your address details:");
			System.out.println(p.getAddressInfo());
			p.getPersonalLoanDocumentsinfo();
		} else {
			System.out.println("Sorry!!");
		}
	}

	void getPersonalLoanDocumentsinfo() {
		System.out.println("All Personal loan documents have been verified!!");
	}

}
