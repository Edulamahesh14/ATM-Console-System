package com.contructor;

public class Mobile {

	// declare
	String brand;
	int price;

	Mobile(){
		//assign values
		 brand = "Samsung";
		 price = 20000;
		System.out.println("Mobile constructor executed");
	}

	 void display(){
		System.out.println("Brand:" + brand);
		System.out.println("Price:" + price);
	}

	public static void main(String[] args) {
		Mobile m = new Mobile();
		m.display();

      	}

}
