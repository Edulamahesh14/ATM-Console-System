package com.contructor;

public class Demo1 {
	int x;
	int y;

	Demo1(){
		this(0);
		System.out.println("No-arg constructor");
	}

	Demo1(int x){
		this(x,0);
		System.out.println("one-arg constructor");
	}

	Demo1(int x, int y){
		this.x = x;
		this.y = y;
		System.out.println("two-arg constructor");
	}


	public static void main(String[] args) {
		System.out.println("Main Method called!");
		Demo1 d = new Demo1();
	}


}
