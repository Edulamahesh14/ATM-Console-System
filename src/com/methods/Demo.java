package com.methods;

public class Demo {
	static void showMessage() {
		System.out.println("Static method called");
	}

	public static void main(String[] args) {
        Demo d = new Demo();
        d.display();
	}

	void display() {
		showMessage();
		System.out.println("Instance method called!");

	}

}
