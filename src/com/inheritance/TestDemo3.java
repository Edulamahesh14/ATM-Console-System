package com.inheritance;

class A {
	void method1() {
		System.out.println("Hello Method1!!");
	}

	void method2() {
		System.out.println("Hello Method2!!");
	}
}

// B is child class or sub class or derived class
// A is parent class or super class or base class

class B extends A {
	void method3() {
		System.out.println("Hello Method3!!");
	}

	void method4() {
		System.out.println("Hello Method4!!");
	}
}

public class TestDemo3 {

	public static void main(String[] args) {
		System.out.println("Main method started!");
		B b = new B();
		b.method1();
		b.method2();
		b.method3();
		b.method4();

	}

}
