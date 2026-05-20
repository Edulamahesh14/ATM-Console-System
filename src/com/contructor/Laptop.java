package com.contructor;

public class Laptop {
    //declare variables
	int laptopId;
	String brand;

	//parameterized constructor
	Laptop(int laptopId,String brand ){
		this.laptopId=laptopId;
		this.brand= brand;
	}

	//No-Arg Constructor (constructor chaining)
	Laptop(){
		this(0, "No Brand");
	System.out.println("Laptop no-arg constructor executed");
	}
	void display() {
		System.out.println("laptopId:"+laptopId);
		System.out.println("brand :"+brand);
	}

	public static void main(String[] args) {
		Laptop l1 = new Laptop();
		Laptop l2 = new Laptop(701, "Dell");
		l1.display();
		l2.display();
	}

}
