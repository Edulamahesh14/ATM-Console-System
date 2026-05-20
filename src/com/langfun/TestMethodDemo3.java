package com.langfun;
import java.util.Scanner;
public class TestMethodDemo3 {

	public static void main(String[] args) {
		System.out.println("Main Method called");

		method1();
	}
	static void method1() {
		System.out.println("Method1 called");
		TestMethodDemo3 t = new TestMethodDemo3();
		t.method2();
		Scanner sc = new Scanner(System.in);


		System.out.println("Enter the age: ");
		int i = sc.nextInt();

		sc.nextLine();
		System.out.println("Enter the Name:");
		String a =sc.nextLine();



		System.out.println("Enter height :");
		float f = sc.nextFloat();

		System.out.println("Enter fee details:");
		double d = sc.nextDouble();

		System.out.println("Enter the Gender:");
		char c = sc.next().charAt(0);

		System.out.println("**** User Info****");
		System.out.println("User name is:"+ a);
		System.out.println("User age is:"+i);
		System.out.println("User height is:"+f);
		System.out.println("User fee is:"+d);
		System.out.println("User Gender is:"+c);
		}

	void method2() {
		System.out.println("method2 is called!");
		method3();
	}
	void method3() {
		System.out.println("method3 is called!");

	}

}
