package com.oopsTask;

public class Smartphone extends Device {

	Smartphone(int power, String brand) {
		super(power, brand);
	}

	void makeacall() {
		System.out.println("makeacall method called!!");
	}
}
