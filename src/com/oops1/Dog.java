package com.oops1;

public class Dog implements Animal {

	@Override
	public void sound() {
		System.out.println("Bow Bow");
	}

	@Override
	public void eat() {
		System.out.println("Anything");
	}

	@Override
	public void sleep() {
		System.out.println("Only morning");
	}

}
