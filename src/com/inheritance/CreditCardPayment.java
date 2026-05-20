package com.inheritance;

public class CreditCardPayment extends Payment {

	public CreditCardPayment(double amount, String customerName) {
		this.customerName = customerName;
		this.amount = amount;
	}

	@Override
	String makePayment() {
		return "Paid using CreditCardPayment";
	}

}
