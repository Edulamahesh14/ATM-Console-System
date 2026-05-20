package com.accessmodifiers01;

class Parent {
	int x = 100;

	void method01() {
		System.out.println("Hello Parent Method!!");
	}

}

class child extends Parent {
	@Override
	void method01() {
		System.out.println("Hello Child Method!!");
	}
}

public class TestAccDemo4 {

	public static void main(String[] args) {
		System.out.println("Main Method Started!");

		child c = new child();
		c.x = 10000;// when the int is final you cannot reassign the values because final cant
					// overide the value of a variable
		System.out.println(c.x);
		c.method01();
	}

}
