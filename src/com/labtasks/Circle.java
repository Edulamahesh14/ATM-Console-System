package com.labtasks;

public class Circle extends Shape {
	int radius;

	public Circle(String name, int radius) {
		this.name = name;
		this.radius = radius;
	}

	@Override
	double calculateArea() {
		return 3.14 * radius * radius;
	}
}
