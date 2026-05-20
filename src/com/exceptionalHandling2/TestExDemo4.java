package com.exceptionalHandling2;

public class TestExDemo4 {

	public static void main(String[] args) {
		System.out.println("main method started!!");
		try {
			System.out.println("in try");
			System.out.println(1000 / 0);

		} catch (Exception e) {
			System.out.println("in catch");
			try {
				System.out.println(10 / 0);
			} catch (Exception e1) {
				e1.printStackTrace();
			}
		}
		System.out.println("Good Morning");
		System.out.println("Main method ended!!");

	}

}
