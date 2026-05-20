package com.inheritance;

public class CashPayment extends Payment {

	public CashPayment(double amount, String customerName) {
		this.customerName = customerName;
		this.amount = amount;
	}

	@Override
	String makePayment() {
		return "Paid using Cash";
	}
}
