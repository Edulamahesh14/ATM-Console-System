package com.inheritance;

public class UPIPayment extends Payment {

	public UPIPayment(String customerName, double amount) {
		this.amount = amount;
		this.customerName = customerName;
	}

	@Override
	String makePayment() {
		return "Paid using UPI";
	}
}
