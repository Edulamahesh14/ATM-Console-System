package com.atmproject;

public class Atm {
	private double balance;
	private int pin;
	private double accountno;

	public double getAccountno() {
		return accountno;
	}

	public void setAccountno(double accountno) {
		this.accountno = accountno;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public int getPin() {
		return pin;
	}

	public void setPin(int pin) {
		this.pin = pin;
	}

	public Atm(double balance, int pin, double accountno) {
		super();
		this.balance = balance;
		this.pin = pin;
		this.accountno = accountno;
	}

	@Override
	public String toString() {
		return "Atm [balance=" + balance + ", pin=" + pin + ", accountno=" + accountno + "]";
	}

}
