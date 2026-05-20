package com.exceptionalHandling2;

public class TestExDemo9 {

	public static void main(String[] args) {
		System.out.println("main method started");

		try {
			System.out.println("in try");
			System.exit(10000);
//			System.out.println(10 / 0);

		} catch (Exception e) {
			System.out.println("in catch");
		} finally {
			System.out.println("in finally");

		}
		System.out.println("main method started");

	}

}
