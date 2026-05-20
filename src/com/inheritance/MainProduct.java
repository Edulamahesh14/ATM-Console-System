package com.inheritance;

public class MainProduct {

	public static void main(String[] args) {
		Clothing c = new Clothing("Lenin", 800);
		System.out.println(c.buy(4));
		System.out.println("Product Name:" + c.productName);
		Product e = new electronics("LG", 8000);
		System.out.println(e.buy(2));

		Product g = new Groceries("Mangalya", 78000);
		System.out.println(g.buy(1));
	}

}
