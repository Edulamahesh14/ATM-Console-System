package com.contructor;

public class Engine {
	int power;

	Engine() {
		this.power = 100;//Data initialization for instance variable
		System.out.println("no-arg constructor with engine");
	}

	Engine(int power) {
		this();
		this.power = power;//Data initialization
		System.out.println("one-arg constructor with engine");
	}

	public static void main(String[] args) {
		Engine e = new Engine();
	}
}

class Car extends Engine {
	int speed;

	Car() {
		this(150, 220);

	}

	Car(int power, int speed) {
		super(power);
		this.speed = speed;

	}

	public static void main(String[] args) {
		Car c = new Car();
		c.display();
	}

	void display() {
		System.out.println("Engine power ="+power);
		System.out.println("Car speed ="+speed);
	}

}
