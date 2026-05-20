package com.methods;

public class Test {

	public static void main(String[] args) {


		display();
	}
	void show() {
		System.out.println("Instance method called");
	}

	static void display() {
		Test t = new Test();
		t.show();

	}



}
