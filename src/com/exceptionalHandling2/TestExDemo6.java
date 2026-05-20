package com.exceptionalHandling2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TestExDemo6 {

	public static void main(String[] args) {
		System.out.println("Main method started!!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String:");
		try {
//			System.out.println("in try");
			String a = sc.nextLine();
			System.out.println("Enter the value :");

			try {
				int b = sc.nextInt();
				System.out.println(a.charAt(b));
			} catch (InputMismatchException e) {
				System.err.println("in catch of InME");
				System.err.println(e.getMessage());
			} finally {
				System.out.println("finally 1");
			}

		} catch (StringIndexOutOfBoundsException e) {
			System.err.println("in catch");
//			System.err.println(e.getMessage());//description of the exception
			System.err.println(e.toString());// description of the exception

//			e.printStackTrace();//description of the exception and location
		} finally {
			System.out.println("finally 2");
		}
		System.out.println("Main method ended!!");
	}

}
