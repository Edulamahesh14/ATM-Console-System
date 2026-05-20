package com.Interfaces;

public class MainFoodOrder {

	public static void main(String[] args) {
		BurgerOrder f = new BurgerOrder(1, "Baalu", 126);
		PizzaOrder f1 = new PizzaOrder(1, "Mahesh", 192);

		f.prepareFood();
		f1.prepareFood();

		f.displayDetails();
		f1.displayDetails();

	}

}
