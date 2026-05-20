package com.abstractClass;

public interface Payment {
	void pay();

	void refund();

	void transactionStatus();

	void cancelPayment();

	void generateInvoice();
}
