package com.accessmodifiers01;

public class TestAccDemo01 {
	// static block
	static {
		System.out.println("Hello Static block!");
	}

	// instance block
	{
		System.out.println("Hello Instance block!");
	}

	// protected constructor
//	protected TestAccDemo01() {
//
//	}

	// protected data
	protected int id4 = 1;
	protected String name4 = "Raghava";

	// protected method
	protected void method05() {
		System.out.println("Hello protected Method");
	}

	// constructor
//	public TestAccDemo01() {
//		System.out.println("Hello Constructor!");
//	}

	// public instance data
	public int id3 = 102;
	public String name3 = "Varma";

	// public instance method
	public void method03() {
		System.out.println("Hello Method 3!");
	}

	// default instance variable
	int id2 = 101;
	String name2 = "Mahesh";

	// default instance method
	void method02() {
		System.out.println("Hello Method!");
	}

	// private instance variable
	private int id = 101;
	private String name = "Mahesh";

	// private instance method
	private void method01() {
		System.out.println("Hello Method!");
	}

	public static void main(String[] args) {
		System.out.println("Hello Main method!");

		// Creating an object of a class
		TestAccDemo01 t1 = new TestAccDemo01();

		// Accessing private data members into a same class
		System.out.println("Accessing private data members within the class !!");
		System.out.println(t1.id);
		System.out.println(t1.name);
		t1.method01();

		// Accessing default data members into a same class
		System.out.println("Accessing default data members within the class !!");
		System.out.println(t1.id2);
		System.out.println(t1.name2);
		t1.method02();

		// Accessing public data members into a same class
		System.out.println("Accessing public data members within the class !!");
		System.out.println(t1.id3);
		System.out.println(t1.name3);
		t1.method03();

		// Accessing protected data members into a same class
		System.out.println("Accessing protected data members within the class !!");
		System.out.println(t1.id4);
		System.out.println(t1.name4);
		t1.method05();

	}

	protected class InnerClass {

	}
}
