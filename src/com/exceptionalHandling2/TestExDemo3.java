package com.exceptionalHandling2;

public class TestExDemo3 {

	public static void main(String[] args) {
		String s = "maheshwithajava";
		System.out.println(s.length());// 15

		String s1 = "null";
		System.out.println(s1.length());// 4

		try {
			System.out.println("in try");
			String s2 = null;
			System.out.println(s2.length());
			System.out.println(10 / 0);

		} catch (NullPointerException e) {
			System.err.println("in catch NE");
		} catch (ArithmeticException e) {
			System.err.println("in catch AE");
		} catch (Exception e) {
			System.err.println("in catch E");
		} catch (Throwable e) {
			System.err.println("in catch Throwable");
		}
		System.out.println("Have a good day!!");
	}

}
