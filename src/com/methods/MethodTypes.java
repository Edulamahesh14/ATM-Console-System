package com.methods;

public class MethodTypes {

	public static void main(String[] args) {
		MethodTypes m = new MethodTypes();
		m.greet();
		m.showNumber(10);

		int value =m.getValue();
		System.out.println(value);

		int multi=m.multiply(2,2);
		System.out.println(multi);
	}
	void greet() {
		System.out.println("Hello");
	}
	void showNumber(int n) {
		System.out.println("Number:"+n);
	}
	int getValue() {
		return 50;
	}
	int multiply(int a, int b) {
		return a*b;
	}
}
