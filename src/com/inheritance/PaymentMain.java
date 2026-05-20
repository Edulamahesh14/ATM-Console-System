package com.inheritance;

public class PaymentMain {

	public static void main(String[] args) {
		CashPayment cp = new CashPayment(5000, "mahesh");
		System.out.println(cp.makePayment());

		CreditCardPayment ccp = new CreditCardPayment(2400, "suresh");
		System.out.println(ccp.makePayment());

		UPIPayment up = new UPIPayment("ram", 2888);
		System.out.println(up.makePayment());
	}

}
