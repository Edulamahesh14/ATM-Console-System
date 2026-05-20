package com.labtasks;

public class SavingsAccount extends Account {

	public SavingsAccount(double balance, String name) {
		this.balance = balance;
		this.name = name;
	}

	@Override
	double calculateInterest() {
		return balance * 0.06;
	}

}
