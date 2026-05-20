package com.exceptionalHandling2;

public class TestExDemo2 {

	public static void main(String[] args) {
		System.out.println("main method started!!");

		try {
			System.out.println("in try");
			System.out.println("Statement1");
			System.out.println(10.0 / 0);
//			System.out.println(10 / 0);
			System.out.println("Statement2");
			System.out.println("Statement3");

		} catch (Exception e) {
			System.err.println("in catch");
		}
		System.out.println("Statement4");
		System.out.println("Statement5");

		System.out.println("main method ended!!");

	}

}
