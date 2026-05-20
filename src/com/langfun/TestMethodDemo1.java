package com.langfun;

//no return type with no arguments
public class TestMethodDemo1 {

	public static void main(String[] args) {
		System.out.println("Main Method Started!");
		//calling
		show();
		TestMethodDemo1 t = new TestMethodDemo1();
		t.display();
		m1();


		}
	void display() {
		System.out.println("Displaying Tv");
		System.out.println("Displaying Theatre");
	}

//no return type and no arguments
	static void show(){
		System.out.println("Good Morning");
		System.out.println("Good Evening");
		System.out.println("All the Best");
	}
	static void m1() {
		m2();
		System.out.println("Hello m1");

	}
	static void m2() {
		System.out.println("Hello m2");
		m3();
	}
	static void m3() {
		System.out.println("Hello m3");
		m4();
	}
	static void m4() {
		System.out.println("Hello m4");
		m5();
	}
	static void m5() {
		System.out.println("Hello m5");
		m6();
	}
	static void m6() {
		System.out.println("Hello m6");
		m7();
	}
	static void m7() {
		System.out.println("Hello m7");
		m8();
	}
	static void m8() {
		System.out.println("Hello m8");
		m9();
	}
	static void m9() {
		System.out.println("Hello m9");
		m10();
	}
	static void m10() {
		System.out.println("Hello m10");
	}
	static {
		System.out.println("Static block");
	}
}
