package com.langfun;

public class Task2Demo {
	static int count = 0;

	 {
		count++;
	}

	public static void main(String[] args) {
		System.out.println("Main method started");
		Task2Demo t = new Task2Demo();
		Task2Demo t1 = new Task2Demo();
		System.out.println("Count:"+count );
	}

}
