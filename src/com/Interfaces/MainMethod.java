package com.Interfaces;

public class MainMethod {

	public static void main(String[] args) {
//		Car c = new Car();-->    normal object creation
//		Vehicle c = new Car();-->upcasting

//		Java checks methods using:
//		reference type at compile time
//		object type at runtime

//		new Car().start();--->anonymous object creation

		Vehicle v1 = new Car();
		Vehicle v2 = new Bike();

		Vehicle v = new Car();

		v1.start();
		v2.start();
	}

}
