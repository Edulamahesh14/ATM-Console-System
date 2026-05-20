package com.abstractClass;

public class CreditCardPayment extends UpiPayment {

	public CreditCardPayment(int id, String name, double amount) {
		super(id, name, amount);
	}

	@Override
	public void pay() {
		System.out.println("Credit Card Payment Success");
	}

	@Override
	public void refund() {
		System.out.println("Credit Card Refund Done");
	}

	@Override
	public void transactionStatus() {
		System.out.println("Credit Card Transaction Completed");
	}
}