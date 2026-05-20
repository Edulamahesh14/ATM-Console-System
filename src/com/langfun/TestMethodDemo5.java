package com.langfun;
import java.util.Scanner;
public class TestMethodDemo5 {

	public static void main(String[] args) {
		System.out.println("Main method called");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter i value:");
		int i = sc.nextInt();
		System.out.println("Enter j value:");
		int j = sc.nextInt();
		subtraction(i,j);


		System.out.println("Enter f1 value:");
		float f1 = sc.nextFloat();
		System.out.println("Enter f2 value:");
		float f2 = sc.nextFloat();
		multiplication( f1, f2);

		System.out.println("Enter d1 value:");
		double d1 = sc.nextDouble();
		System.out.println("Enter d2 value:");
		double d2 = sc.nextDouble();
		Division( d1, d2);

		System.out.println("Enter l1 value:");
		long l1 = sc.nextLong();
		System.out.println("Enter l2 value:");
		long l2 = sc.nextLong();
		Modulus(l1, l2);   // method call

	}

	static void multiplication(float f1, float f2) {
		System.out.println("multiplication method called!");
		float f= f1*f2;
		System.out.println("multiplication value:"+f);
	}

	static void subtraction(int i, int j) {
		System.out.println("subtraction method called!");
		int k= i-j;
		System.out.println("Subtraction value:"+k);
	}

	static void Division(double d1, double d2) {
		System.out.println("Division method called!");
		double d=d1/d2;
		System.out.println("Division value:"+d);
	}


	static void Modulus(long l1, long l2) {
		System.out.println("Modulus method called!");
		long l=l1%l2;
		System.out.println("Modulus value:"+l);
	}

}
