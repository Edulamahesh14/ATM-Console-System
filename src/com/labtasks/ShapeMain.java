package com.labtasks;

public class ShapeMain {

	public static void main(String[] args) {
		Circle c = new Circle("circle", 5);

		System.out.println("Circle Area:" + c.calculateArea());

		Rectangle r = new Rectangle(20, 30);
		System.out.println("rectangle area:" + r.calculateArea());
	}

}
