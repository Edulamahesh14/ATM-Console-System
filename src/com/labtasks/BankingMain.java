package com.labtasks;

public class BankingMain {

	public static void main(String[] args) {
		System.out.println("main method called!");
		CurrentAccount ca = new CurrentAccount(2000000, "SBIN");
		System.out.println("Current Account:" + ca.calculateInterest());

		SavingsAccount sa = new SavingsAccount(10000, "IDBI");
		System.out.println("Saving Account:" + sa.calculateInterest());
	}

}
