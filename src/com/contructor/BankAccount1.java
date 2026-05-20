package com.contructor;

public class BankAccount1 {
	String accHolderName;
	int accNumber;
	int balance;

	BankAccount1(String accHolderName, int accNumber, int balance) {
		this.accHolderName = accHolderName;
		this.accNumber = accNumber;
		this.balance = balance;
	}

	public static void main(String[] args) {
		BankAccount1 b = new BankAccount1("Mahesh", 12345, 50000);
		System.out.println(b.accHolderName);
		System.out.println(b.accNumber);
		System.out.println(b.balance);
	}

}
