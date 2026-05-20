package com.exceptionalHandling2;

public class TestExDemo8 {

	public static void main(String[] args) {
		System.out.println("main method started!!");
		try {
			System.out.println("in try");
			System.out.println(10 / 0);
		} catch (ArithmeticException e) {
			System.err.println("in catch!!");
		} finally {
			System.out.println("in finally 1");

			try {
				System.out.println(10 / 0);
			} catch (ArithmeticException e) {
				System.err.println("in catch 2");
			} finally {
				System.out.println("in finally 2");
			}
		}
		System.out.println("main method ended!!");
	}

}
