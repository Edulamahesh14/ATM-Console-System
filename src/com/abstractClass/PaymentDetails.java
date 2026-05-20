package com.abstractClass;

public abstract class PaymentDetails implements Payment {

	int paymentId;
	String customerName;
	double amount;

	public PaymentDetails(int paymentId, String customerName, double amount) {
		this.paymentId = paymentId;
		this.customerName = customerName;
		this.amount = amount;
	}

	public void showDetails() {
		System.out.println(paymentId);
		System.out.println(customerName);
		System.out.println(amount);
	}

	@Override
	public void transactionStatus() {
		System.out.println("Transaction Processing...");
	}
}