package com.oopsTask;

public class Device {
	int power;
	String brand;

	Device(int power, String brand) {
		this.brand = brand;
		this.power = power;
	}

	void ShowDetails() {
		System.out.println("showdetails method called!!");
		System.out.println(power);
		System.out.println(brand);
	}
}
