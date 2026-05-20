package com.oops1;

public class Cat implements Animal {

	@Override
	public void sound() {
		System.out.println("Meow meow !");
	}

	@Override
	public void eat() {
		System.out.println("cat can eat rat!");
	}

	@Override
	public void sleep() {
		System.out.println("cat can sleep mornings also!");
	}

}
