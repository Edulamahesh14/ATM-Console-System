package com.contructor;

public class TestC {
    int x=10;

	public static void main(String[] args) {
		System.out.println("main method called");
		TestC t = new TestC();
		t.display();
	}
	void display() {
		int x=100;
		System.out.println("method called");
		System.out.println(this.x);
		System.out.println(x);
	}


}
