package com.langfun;
import java.util.Scanner;
public class TestMethodsDemo2 {

	public static void main(String[] args) {
		System.out.println("Main method Called!");
		TestMethodsDemo2 t1 = new TestMethodsDemo2();
		t1.m1();
		method1();

	}
	static void method1() {
		System.out.println("Hello Method1 called!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the name of the Hero:");
		String hero = sc.next();
		System.out.println(hero);
	}
	void m1() {
				System.out.println("m1 method called");
	}

}
