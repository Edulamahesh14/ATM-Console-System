package com.contructor;

public class Parent {

	public Parent(){
		System.out.println("Parent constructor");
	}
	public static void main(String[] args) {

	}

}

class Child extends Parent {

	Child(){
		super();
		System.out.println("Child constructor");
	}
	public static void main(String[] args) {
		Child c = new Child();
	}

}
