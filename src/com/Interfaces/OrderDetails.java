package com.Interfaces;

class BurgerOrder extends OrderDetails {
	public BurgerOrder(int orderId, String customerName, double price) {
		super(orderId, customerName, price);
	}

	@Override
	public void prepareFood() {
		System.out.println("BurgerOrder is ready!");
	}

	@Override
	void displayDetails() {
		System.out.println("Name of the custmer:" + customerName);
		System.out.println("Id :" + orderId);
		System.out.println("Price :" + price);
	}

}

class PizzaOrder extends OrderDetails {
	public PizzaOrder(int orderId, String customerName, double price) {
		super(orderId, customerName, price);
	}

	@Override
	public void prepareFood() {
		System.out.println("PizzaOrder is ready!");
	}

	@Override
	void displayDetails() {
		System.out.println("Name of the custmer:" + customerName);
		System.out.println("Id :" + orderId);
		System.out.println("Price :" + price);
	}

}

public abstract class OrderDetails implements FoodOrder {
	int orderId;
	String customerName;
	double price;

	public OrderDetails(int orderId, String customerName, double price) {
		this.customerName = customerName;
		this.orderId = orderId;
		this.price = price;
	}

	void displayDetails() {
		System.out.println("displayDetails method called!");
	}

}
