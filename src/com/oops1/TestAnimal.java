package com.oops1;

import java.util.ArrayList;
import java.util.List;

public class TestAnimal {

	public static void main(String[] args) {

		List l = new ArrayList();
		l.add(10);
		// creating an object
		System.out.println("****************Cat Object info");
		Animal c = new Cat();
		c.eat();
		c.sound();
		c.sleep();
		c.walk();
		Animal.breath();

		System.out.println(Animal.x);
		System.out.println("****************Dog Object info");
		Animal d = new Dog();
		d.eat();
		d.sound();
		d.sleep();
		d.walk();
		Animal.breath();

		System.out.println("*****************Monkey Object Info");
		Animal m = new Monkey();
		m.eat();
		m.sound();
		m.sleep();
		m.walk();
		Animal.breath();
	}

}
