package com.methods;

public class TaskMethod1 {
   	public static void main(String[] args) {
		printHello();
		printNumber(10);
		int c =sum(100,100);
		System.out.println("Sum of two integers:"+c);
	}

	static void printHello(){
		System.out.println("Hello, Java!");
	}

	static void printNumber(int n){
		System.out.println("Given Number:"+n);
	}

	static int sum(int a, int b) {
		int c = a+b;
		return c;
	}


}
