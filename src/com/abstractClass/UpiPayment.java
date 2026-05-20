package com.abstractClass;

public class UpiPayment extends PaymentDetails {

	public UpiPayment(int id, String name, double amount) {
		super(id, name, amount);
	}

	@Override
	public void pay() {
		System.out.println("UPI Payment Success");
	}

	@Override
	public void refund() {
		System.out.println("UPI Refund Initiated");
	}

	@Override
	public void cancelPayment() {
		System.out.println("UPI Payment was cancelled");
	}

	@Override
	public void generateInvoice() {
		System.out.println("Invoice generated successfully");
	}

}
