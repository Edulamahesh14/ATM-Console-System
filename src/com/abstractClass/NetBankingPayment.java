package com.abstractClass;

public class NetBankingPayment extends CreditCardPayment {

	public NetBankingPayment(int id, String name, double amount) {
		super(id, name, amount);
	}

	@Override
	public void pay() {
		System.out.println("Netbanking Payment Success");
	}

	@Override
	public void refund() {
		System.out.println("Netbanking Refund Done");
	}

	@Override
	public void cancelPayment() {
		System.out.println("Payment was cancelled");
	}

	@Override
	public void generateInvoice() {
		System.out.println("Invoice generated successfully");

	}

}
