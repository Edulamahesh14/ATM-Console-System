package com.Interfaces;

public class Car implements Vehicle {

	@Override
	public void start() {
		System.out.println("Car starts with key");
	}

	public void musicSystem() {
		System.out.println("Car has music system");
	}

}
