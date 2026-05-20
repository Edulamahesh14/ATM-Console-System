package com.contructor;

public class Person1 {
    String name;

	Person1(){
		System.out.println("Default constructor");
	}

	 Person1(String name){
		this();
		this.name=name;
	}

	public static void main(String[] args) {
		Person1 p = new Person1("John");
		p.display();
	}

	void display() {
		System.out.println("Name:"+name);
	}

}
