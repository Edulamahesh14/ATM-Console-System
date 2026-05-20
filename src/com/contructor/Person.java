package com.contructor;

public class Person {
	//declare
	String name;
	int age;

	//parameterized constructor
	//you just pass the variables and give arguments
	Person(String name, int age){
		this.name=name;
		this.age=age;
		System.out.println("Person constructor executed");
	}

	//instance method
	void display(){
	 System.out.println("Name:"+name);
	 System.out.println("Age:"+age);
	}

	//main method
	public static void main(String[] args) {
		Person p = new Person("Amith",25);
        p.display();
	}

}
