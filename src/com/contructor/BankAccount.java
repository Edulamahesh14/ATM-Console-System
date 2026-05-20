package com.contructor;

public class BankAccount {

	String accountHolder;
	int balance;
	boolean isActive;

	BankAccount() {
		this.accountHolder = "Unknown";
		this.balance = 1000;
		this.isActive = true;
		System.out.println("BankAccount constructor executed");
	}

	void displayAccount(){
		System.out.println("Account Holder:"+ accountHolder);
		System.out.println("Balance:"+ balance);
		System.out.println("Active:"+ isActive);
	}

	public static void main(String[] args) {
		BankAccount b1 = new BankAccount();
		BankAccount b2 = new BankAccount();

        b1.displayAccount();
        b2.displayAccount();
	}

}
