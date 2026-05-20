package com.contructor;

public class Base {
	Base() {
		System.out.println("Base no-arg");
	}

	Base(int x) {
		System.out.println("Base one-arg");
	}
	public static void main(String[] args) {
		System.out.println("main method called!");
	}
}

 class Derived extends Base {
	Derived() {
      this(0);
      System.out.println("Derived no-arg");
	}

	Derived(int x) {
		super(0);
		System.out.println("Derived one-arg");

	}

	public static void main(String[] args) {
		Derived d = new Derived();
	}

}
