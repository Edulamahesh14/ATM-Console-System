package com.abstractClass;

public class MainTest {

	public static void main(String[] args) {

		Payment p1 = new UpiPayment(1, "Ravi", 5000);

		p1.pay();
		p1.refund();
		p1.transactionStatus();

		System.out.println("----------------");

		Payment p2 = new CreditCardPayment(2, "Arun", 8000);

		p2.pay();
		p2.refund();
		p2.transactionStatus();
	}
}