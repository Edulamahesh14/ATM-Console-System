package com.inheritance;

public class Groceries implements Product {
	String productName;
	int price;

	public Groceries(String productName, int price) {
		this.productName = productName;
		this.price = price;
	}

	@Override
	public int buy(int quantity) {
		int total = price * quantity;
		return total;
	}

}
