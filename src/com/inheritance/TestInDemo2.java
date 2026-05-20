package com.inheritance;

interface Interf1 {
	void method1();

	void method2();
}

interface Interf2 {
	void method2();

	void method3();
}

interface Interf3 extends Interf2, Interf1 {

}

class InterfImpl implements Interf3 {

	@Override
	public void method2() {
		System.out.println("Hello method2!!");
	}

	@Override
	public void method3() {
		System.out.println("Hello method3!!");
	}

	@Override
	public void method1() {
		System.out.println("Hello method1!!");
	}

}

public class TestInDemo2 {
	public static void main(String[] args) {
		Interf3 il = new InterfImpl();
		il.method2();
		il.method3();
		il.method1();

	}
}
