package com.labtasks;

public class CurrentAccount extends Account {
	public CurrentAccount(double balance, String name) {
		this.balance = balance;
		this.name = name;
	}

	@Override
	double calculateInterest() {
		return balance * 0.02;
	}

}
