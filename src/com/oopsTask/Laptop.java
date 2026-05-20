package com.oopsTask;

public class Laptop extends Device {

	Laptop(int power, String brand) {
		super(power, brand);
	}

	void Openlid() {
		System.out.println("Openlid method called!!");
	}
}
