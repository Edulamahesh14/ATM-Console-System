package com.exceptionalHandling2;

//try catch finally
public class TestExDemo7 {

	public static void main(String[] args) {

		try {
			System.out.println("in try");
//			System.out.println(10/0);
		} catch (ArithmeticException e) {
			System.out.println("in catch AE");
		} catch (Exception e1) {
			System.out.println("in catch E");
		}

		finally {
			System.out.println("in finally");
		}
	}

}
