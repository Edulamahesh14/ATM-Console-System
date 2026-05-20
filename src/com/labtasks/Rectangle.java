package com.labtasks;

public class Rectangle extends Shape {
	int length;
	int breadth;

	public Rectangle(int length, int breadth) {
		this.length = length;
		this.breadth = breadth;
	}

	@Override
	double calculateArea() {
		return length * breadth;

	}

}
