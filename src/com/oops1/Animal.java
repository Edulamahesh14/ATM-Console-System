package com.oops1;

public interface Animal {

	public static final int x = 10;

//Declaration or service specification
	public abstract void sound();

	public abstract void eat();

	public abstract void sleep();

	public default void walk() {
		System.out.println("Animals can Walk");
		method4();
	}

	public static void breath() {
		System.out.println("Every Animal Breath!!");
	}

	// from 1.8
	default void method2() {
		System.out.println("Hello Method2");
	}

	public static void main(String[] args) {
		System.out.println("Main method started !");
		method3();
		breath();
	}

	// from 1.8
	static void method3() {
		// the final field Animal.x cannot be assigned
		System.out.println(x);
		System.out.println("Hello method 3");

	}

	// from 1.9
	private void method4() {
		System.out.println("Hello method4!");
	}

	private void method5() {
		System.out.println("Hello !!!");
		System.out.println("Welcome !!!");
		System.out.println("Good day !!!");

	}
}
