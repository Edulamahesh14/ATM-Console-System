package com.oops1;

public class Monkey implements Animal {

	@Override
	public void sound() {
		System.out.println("Kichkichkcih");
	}

	@Override
	public void eat() {
		System.out.println("Eat banana");
	}

	@Override
	public void sleep() {
		System.out.println("Monkey can sleep like humans!");
	}

	public void walk() {
		System.out.println("Monkey can walk and Jump!!!");
	}

}
